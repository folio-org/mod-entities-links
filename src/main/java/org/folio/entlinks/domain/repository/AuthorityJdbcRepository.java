package org.folio.entlinks.domain.repository;

import static org.folio.entlinks.utils.JdbcUtils.getFullPath;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.folio.entlinks.domain.entity.Authority;
import org.folio.entlinks.domain.mapper.AuthorityRowMapper;
import org.folio.spring.FolioExecutionContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.SqlArrayValue;
import org.springframework.stereotype.Repository;

/**
 * Reads authorities from the schema of a given tenant (e.g. the central tenant of a consortium).
 *
 * <p>Only the schema-qualified table name is formatted into the SQL. All values are bound as one
 * array parameter ({@code = ANY(?)}), so the SQL text is the same for any number of values.
 */
@Repository
public class AuthorityJdbcRepository {
  private static final String AUTHORITY_TABLE = "authority";
  private static final String UUID_SQL_TYPE = "uuid";
  private static final String VARCHAR_SQL_TYPE = "varchar";

  private final JdbcTemplate jdbcTemplate;
  private final FolioExecutionContext folioExecutionContext;

  public AuthorityJdbcRepository(JdbcTemplate jdbcTemplate, FolioExecutionContext folioExecutionContext) {
    this.jdbcTemplate = jdbcTemplate;
    this.folioExecutionContext = folioExecutionContext;
  }

  @SuppressWarnings("java:S2077") // only the schema-qualified table name is formatted; values are bound
  public List<Authority> findAllByIdInAndDeletedFalse(Collection<UUID> ids, String tenantId) {
    if (ids == null || ids.isEmpty()) {
      return List.of();
    }
    var sql = "SELECT * FROM %s WHERE id = ANY(?) AND deleted = false".formatted(authorityTable(tenantId));
    return jdbcTemplate.query(sql, new AuthorityRowMapper(), uuidArray(ids));
  }

  @SuppressWarnings("java:S2077") // only the schema-qualified table name is formatted; values are bound
  public List<Authority> findByNaturalIdInAndDeletedFalse(Collection<String> ids, String tenantId) {
    if (ids == null || ids.isEmpty()) {
      return List.of();
    }
    var sql = "SELECT * FROM %s WHERE natural_id = ANY(?) AND deleted = false".formatted(authorityTable(tenantId));
    return jdbcTemplate.query(sql, new AuthorityRowMapper(), varcharArray(ids));
  }

  @SuppressWarnings("java:S2077") // only the schema-qualified table name is formatted; values are bound
  public List<UUID> findExistingIdsByIdsAndDeletedFalse(Collection<UUID> ids, String tenantId) {
    if (ids == null || ids.isEmpty()) {
      return List.of();
    }
    var sql = "SELECT id FROM %s WHERE id = ANY(?) AND deleted = false".formatted(authorityTable(tenantId));
    return jdbcTemplate.query(sql, (rs, rowNum) -> UUID.fromString(rs.getString("id")), uuidArray(ids));
  }

  @SuppressWarnings("java:S2077") // only the schema-qualified table name is formatted; values are bound
  public Map<UUID, String> findAuthorityNaturalIdsByIdsAndDeletedFalse(Collection<UUID> ids, String tenantId) {
    if (ids == null || ids.isEmpty()) {
      return Collections.emptyMap();
    }
    var sql = "SELECT id, natural_id FROM %s WHERE id = ANY(?) AND deleted = false"
      .formatted(authorityTable(tenantId));
    return jdbcTemplate.query(sql, rs -> {
      var result = new HashMap<UUID, String>();
      while (rs.next()) {
        result.put(UUID.fromString(rs.getString("id")), rs.getString("natural_id"));
      }
      return result;
    }, uuidArray(ids));
  }

  private String authorityTable(String tenantId) {
    return getFullPath(folioExecutionContext, tenantId, AUTHORITY_TABLE);
  }

  private static SqlArrayValue uuidArray(Collection<UUID> ids) {
    return new SqlArrayValue(UUID_SQL_TYPE, ids.toArray());
  }

  private static SqlArrayValue varcharArray(Collection<String> values) {
    return new SqlArrayValue(VARCHAR_SQL_TYPE, values.toArray());
  }
}

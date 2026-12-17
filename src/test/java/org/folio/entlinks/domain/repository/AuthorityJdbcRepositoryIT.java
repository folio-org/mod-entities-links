package org.folio.entlinks.domain.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;
import static org.folio.support.base.TestConstants.CENTRAL_TENANT_ID;
import static org.mockito.Mockito.when;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.folio.entlinks.domain.entity.Authority;
import org.folio.spring.FolioExecutionContext;
import org.folio.spring.FolioModuleMetadata;
import org.folio.spring.testing.extension.EnablePostgres;
import org.folio.spring.testing.type.IntegrationTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.JdbcTest;
import org.springframework.boot.test.autoconfigure.json.AutoConfigureJson;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.cache.CacheManager;
import org.springframework.cache.support.NoOpCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@IntegrationTest
@JdbcTest
@EnablePostgres
@AutoConfigureJson
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(AuthorityJdbcRepositoryIT.TestCacheConfig.class)
class AuthorityJdbcRepositoryIT {

  private @Autowired JdbcTemplate jdbcTemplate;
  private @MockitoBean FolioExecutionContext context;
  private AuthorityJdbcRepository repository;

  @BeforeEach
  void setUp() {
    repository = new AuthorityJdbcRepository(jdbcTemplate, context);
    when(context.getFolioModuleMetadata()).thenReturn(new FolioModuleMetadata() {
      @Override
      public String getModuleName() {
        return null;
      }

      @Override
      public String getDBSchemaName(String tenantId) {
        return "public";
      }
    });
  }

  @Test
  void shouldFindNotDeletedAuthoritiesByIds() {
    var activeId = insertAuthority("n0001", false);
    var deletedId = insertAuthority("n0002", true);

    var result = repository.findAllByIdInAndDeletedFalse(
      List.of(activeId, deletedId, UUID.randomUUID()), CENTRAL_TENANT_ID);

    assertThat(result).singleElement().satisfies(authority -> {
      assertThat(authority.getId()).isEqualTo(activeId);
      assertThat(authority.getNaturalId()).isEqualTo("n0001");
    });
  }

  @Test
  void shouldFindNotDeletedAuthoritiesByNaturalIds() {
    var activeId = insertAuthority("n0001", false);
    insertAuthority("n0002", true);
    insertAuthority("n0003", false);

    var result = repository.findByNaturalIdInAndDeletedFalse(List.of("n0001", "n0002", "n9999"), CENTRAL_TENANT_ID);

    assertThat(result).extracting(Authority::getId).containsExactly(activeId);
  }

  @Test
  void shouldMatchNaturalIdContainingQuoteExactly() {
    var quotedId = insertAuthority("n'0001", false);
    insertAuthority("n0001", false);

    var result = repository.findByNaturalIdInAndDeletedFalse(List.of("n'0001"), CENTRAL_TENANT_ID);

    assertThat(result).extracting(Authority::getId).containsExactly(quotedId);
  }

  @Test
  void shouldTreatSqlInNaturalIdAsPlainValue() {
    insertAuthority("n0001", false);

    var result = repository.findByNaturalIdInAndDeletedFalse(List.of("x') OR ('1'='1"), CENTRAL_TENANT_ID);

    assertThat(result).isEmpty();
  }

  @Test
  void shouldFindExistingNotDeletedIds() {
    var activeId = insertAuthority("n0001", false);
    var deletedId = insertAuthority("n0002", true);

    var result = repository.findExistingIdsByIdsAndDeletedFalse(
      List.of(activeId, deletedId, UUID.randomUUID()), CENTRAL_TENANT_ID);

    assertThat(result).containsExactly(activeId);
  }

  @Test
  void shouldFindNaturalIdsOfNotDeletedAuthoritiesByIds() {
    var activeId = insertAuthority("n0001", false);
    var deletedId = insertAuthority("n0002", true);

    var result = repository.findAuthorityNaturalIdsByIdsAndDeletedFalse(
      List.of(activeId, deletedId), CENTRAL_TENANT_ID);

    assertThat(result).containsExactly(entry(activeId, "n0001"));
  }

  @Test
  void shouldReturnEmptyResultForEmptyInput() {
    assertThat(repository.findAllByIdInAndDeletedFalse(List.of(), CENTRAL_TENANT_ID)).isEmpty();
    assertThat(repository.findByNaturalIdInAndDeletedFalse(null, CENTRAL_TENANT_ID)).isEmpty();
    assertThat(repository.findExistingIdsByIdsAndDeletedFalse(List.of(), CENTRAL_TENANT_ID)).isEmpty();
    assertThat(repository.findAuthorityNaturalIdsByIdsAndDeletedFalse(null, CENTRAL_TENANT_ID)).isEmpty();
  }

  private UUID insertAuthority(String naturalId, boolean deleted) {
    var id = UUID.randomUUID();
    var userId = UUID.randomUUID();
    var now = Timestamp.from(Instant.now());
    jdbcTemplate.update("""
        INSERT INTO authority (id, natural_id, deleted, created_date, updated_date,
                               created_by_user_id, updated_by_user_id)
        VALUES (?, ?, ?, ?, ?, ?, ?)
        """, id, naturalId, deleted, now, now, userId, userId);
    return id;
  }

  @TestConfiguration
  static class TestCacheConfig {
    @Bean
    public CacheManager cacheManager() {
      return new NoOpCacheManager();
    }
  }
}

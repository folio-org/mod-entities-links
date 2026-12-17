## v5.1.0 YYYY-mm-DD
### Breaking changes
* Description ([ISSUE](https://folio-org.atlassian.net/browse/ISSUE))

### New APIs versions
* Provides `API_NAME vX.Y`
* Requires `API_NAME vX.Y`

### Features
* Enhance error handling for constraint violations ([MODELINKS-410](https://folio-org.atlassian.net/browse/MODELINKS-410))
* Hide relationshipType in sftHeadings for fqm ([MODELINKS-425](https://folio-org.atlassian.net/browse/MODELINKS-425))
* Add shared, tenant_id, tenant_name fields for fqm ([MODELINKS-413](https://folio-org.atlassian.net/browse/MODELINKS-413))
* Add number_of_links field for fqm ([MODELINKS-426](https://folio-org.atlassian.net/browse/MODELINKS-426))

### Bug fixes
* Fix FQM querying for authority see-from and see-also-from relationship types  ([MODELINKS-423](https://folio-org.atlassian.net/browse/MODELINKS-423))
* Add validation for Authority record creation during Data Import ([MODELINKS-417](https://folio-org.atlassian.net/browse/MODELINKS-417))
* Fix x-fqm-source/x-fqm-value-source-api conflicts for fqm ([MODELINKS-429](https://folio-org.atlassian.net/browse/MODELINKS-429))
* Set "permissions: contents: read" in maven.yml ([FOLIO-4553](https://folio-org.atlassian.net/browse/FOLIO-4553))
* Pass URL header from Kafka message into execution context ([MODELINKS-441](https://folio-org.atlassian.net/browse/MODELINKS-441))
* Bind values as parameters in AuthorityJdbcRepository queries ([MODELINKS-450](https://folio-org.atlassian.net/browse/MODELINKS-450))

### Tech Dept
* Remove use of deprecated folio-spring-system-user ([MODELINKS-339](https://folio-org.atlassian.net/browse/MODELINKS-339))
* Remove use of deprecated TempSettingsMigrationService ([MODELINKS-380](https://folio-org.atlassian.net/browse/MODELINKS-380))

### Dependencies
* Bump `LIB_NAME` from `OLD_VERSION` to `NEW_VERSION`
* Add `LIB_NAME VERSION`
* Remove `LIB_NAME`

---

## v5.0.0 2026-04-16
### Breaking changes
* Use internal module configuration instead of shared configuration from mod-settings ([MODELINKS-376](https://folio-org.atlassian.net/browse/MODELINKS-376))
* Migrate to Spring Boot 4.0.x ([MODELINKS-349](https://folio-org.atlassian.net/browse/MODELINKS-349))
* Remove Authority, AuthorityDataStat propagation, remove unused authority data stat properties ([MODELINKS-383](https://folio-org.atlassian.net/browse/MODELINKS-383))

### New APIs versions
* Provides `instance-authority-links-statistics v3.0`
* Provides `instance-authority-links v2.2`
* Provides `authority-identifier-types v1.0`
* Provides `authority-heading-types v1.0`
* Provides `authorities-config v1.0`
* Change `instance-storage` from required to optional ([MODELINKS-378](https://folio-org.atlassian.net/browse/MODELINKS-378))
* Change `mapping-rules-provider` from required to optional ([MODELINKS-379](https://folio-org.atlassian.net/browse/MODELINKS-379))
* Add optional `mapping-metadata-provider v1.1`

### Features
* Pass userId from authority kafka event to link update events ([MODELINKS-322](https://folio-org.atlassian.net/browse/MODELINKS-322))
* Allow updating controlled subfields ([MODELINKS-326](https://folio-org.atlassian.net/browse/MODELINKS-326))
* Extend Authority Statistics model with shared flag. Filter out shared records from bib report ([MODELINKS-312](https://folio-org.atlassian.net/browse/MODELINKS-312))
* Pass userId to folioExecutionContext on authority update propagation ([MODELINKS-364](https://folio-org.atlassian.net/browse/MODELINKS-364))
* Move consumption of authority DI events from mod-inventory ([APPAUTHREC-3](https://folio-org.atlassian.net/browse/APPAUTHREC-3))
* Subscribe to event indicating import job cancellation and cache jobs IDs ([MODELINKS-399](https://folio-org.atlassian.net/browse/MODELINKS-399))
* Filter data import events for a canceled job ([MODELINKS-400](https://folio-org.atlassian.net/browse/MODELINKS-400))
* Create migration script for entities links: drop duplicate links/authorities/sats ([MODELINKS-388](https://folio-org.atlassian.net/browse/MODELINKS-388))
* Add authorities integration with FQM ([MODELINKS-373](https://folio-org.atlassian.net/browse/MODELINKS-373))
* Implement collection retrieval endpoint for authority identifier types ([MODELINKS-401](https://folio-org.atlassian.net/browse/MODELINKS-401))
* Implement collection retrieval endpoint for authority heading types ([MODELINKS-404](https://folio-org.atlassian.net/browse/MODELINKS-404))
* Consolidate authority_archive into authority using soft-delete (deleted flag) ([MODELINKS-403](https://folio-org.atlassian.net/browse/MODELINKS-403))
* Support identifiers' type names for FQM ([MODELINKS-405](https://folio-org.atlassian.net/browse/MODELINKS-405))
* Support notes' type names for FQM ([MODELINKS-406](https://folio-org.atlassian.net/browse/MODELINKS-406))
* Add handlers for ConstraintViolationException and CqlQueryValidationException ([MODELINKS-407](https://folio-org.atlassian.net/browse/MODELINKS-407))
* Adjust FQM authority schema to hide several fields ([MODELINKS-409](https://folio-org.atlassian.net/browse/MODELINKS-409))

### Bug fixes
* Fix authority source file propagation to propagate all codes ([MODELINKS-315](https://folio-org.atlassian.net/browse/MODELINKS-315))
* Fix instance-authority link record propagation to member tenants ([MODELINKS-319](https://folio-org.atlassian.net/browse/MODELINKS-319))
* Fix outdated linking rules by removing the cache for linking rules ([MODELINKS-333](https://folio-org.atlassian.net/browse/MODELINKS-333))
* Remove unused search.authorities.collection.get permission ([MODELINKS-336](https://folio-org.atlassian.net/browse/MODELINKS-336))
* Update Authority source file name FROM LC Demographic Group Terms (LCFGT) TO LC Demographic Group Terms (LCDGT) ([MODELINKS-342](https://folio-org.atlassian.net/browse/MODELINKS-342))
* Update translations for heading type and metadata fields ([MODELINKS-408](https://folio-org.atlassian.net/browse/MODELINKS-408))

### Tech Dept
* Re-work all s3 related envs var and standardization ([MODELINKS-324](https://folio-org.atlassian.net/browse/MODELINKS-324))
* Refactor code to comply with Checkstyle method length limit (max 50 lines) ([MODELINKS-356](https://folio-org.atlassian.net/browse/MODELINKS-356))
* Refactor ModuleDescriptor for eureka ([MODELINKS-251](https://folio-org.atlassian.net/browse/MODELINKS-251))
* Improve Docker Compose setup for local development ([MODELINKS-343](https://folio-org.atlassian.net/browse/MODELINKS-343))
* Use GitHub Workflow` for build ([MODELINKS-381](https://folio-org.atlassian.net/browse/MODELINKS-381))

### Dependencies
* Bump `spring-boot` from `3.4.3` to `4.0.2`
* Bump `folio-spring-support` from `9.0.0` to `10.0.0`
* Bump `folio-service-tools` from `5.0.0` to `6.0.0`
* Bump `folio-s3-client` from `2.3.0` to `3.0.0`
* Bump `mod-record-specifications-dto` from `2.0.0` to `3.0.0`
* Bump `aws-sdk-java` from `2.31.0` to `2.42.34`
* Add `folio-spring-tenant-settings 10.0.0`
* Add `data-import-processing-core 5.0.0`
* Add `spring-boot-starter-kafka`
* Add `spring-boot-starter-jackson`
* Remove `spring-kafka`
* Remove `spring-retry`
* Remove `jackson-datatype-jsr310`
* Remove `jackson-module-jaxb-annotations`
* Remove `jackson-datatype-jdk8`

---

## v4.0.0 2025-03-14
### Breaking changes
* Upgrade to Java 21 ([MODELINKS-300](https://folio-org.atlassian.net/browse/MODELINKS-300))

### Features
* Refactor subfield handling and improve link suggestion logic ([MODELINKS-268](https://folio-org.atlassian.net/browse/MODELINKS-268))
* Keep subfield order in authority control logic ([MODELINKS-277](https://folio-org.atlassian.net/browse/MODELINKS-277))
* Filter full specification updated event based on specification `family` and `profile` ([MODELINKS-276](https://folio-org.atlassian.net/browse/MODELINKS-276))
* Add aatfg to the list of prefixes for Art & Architecture authority file ([MODELINKS-272](https://folio-org.atlassian.net/browse/MODELINKS-272))
* Extend Authority with namedEvent, sftNamedEvent, and saftNamedEvent fields ([MODELINKS-294](https://folio-org.atlassian.net/browse/MODELINKS-294))
* Extend Authority with additional fields ([MODELINKS-117](https://folio-org.atlassian.net/browse/MODELINKS-117))
* Include additional Authority fields in difference calculation ([MODELINKS-117](https://folio-org.atlassian.net/browse/MODELINKS-117))
* Extend Authority linking rules for 110/111 fields ([MODELINKS-311](https://folio-org.atlassian.net/browse/MODELINKS-311))

### Bug fixes
* Fix context mix-up on data propagation ([MODELINKS-273](https://folio-org.atlassian.net/browse/MODELINKS-273))
* Close input stream on s3 file read ([MODELINKS-278](https://folio-org.atlassian.net/browse/MODELINKS-278))
* Shadow copies of deleted Shared MARC authority from Central tenant are not deleted from Member tenants
  after specified retention period ([MODELINKS-279](https://folio-org.atlassian.net/browse/MODELINKS-279))
* Fix persisting createdBy and updatedBy user id for authority source file shadow copies in ECS ([MODELINKS-244](https://folio-org.atlassian.net/browse/MODELINKS-244))
* Prevent Authority version increment after Instance Links update in ECS ([MODELINKS-279](https://folio-org.atlassian.net/browse/MODELINKS-279))
* Fix documentation generation github workflow  ([MODELINKS-291](https://folio-org.atlassian.net/browse/MODELINKS-291))
* Fix specification consumer startup  ([MODELINKS-298](https://folio-org.atlassian.net/browse/MODELINKS-298))
* Fix long authority source file update/delete operation ([MODELINKS-299](https://folio-org.atlassian.net/browse/MODELINKS-299))

### Tech Dept
* Add missing interface `source-storage-batch` dependency in module descriptor ([MODELINKS-275](https://folio-org.atlassian.net/browse/MODELINKS-275))
* Add migration for deleted authorities ([MODELINKS-270](https://folio-org.atlassian.net/browse/MODELINKS-270))
* Add users.item.put to tenant endpoint module permissions ([MODELINKS-292](https://folio-org.atlassian.net/browse/MODELINKS-292))

### Dependencies
* Bump `spring-boot` from `3.3.5` to `3.4.3`
* Bump `folio-spring-support` from `8.2.1` to `9.0.0`
* Bump `folio-service-tools` from `4.1.1` to `5.0.0`
* Bump `folio-s3-client` from `2.2.0` to `2.3.0`
* Bump `mod-record-specifications-dto` from `1.0.2` to `2.0.0`
* Bump `aws-sdk-java` from `2.29.5` to `2.31.0`
* Bump `mapstruct` from `1.6.2` to `1.6.3`

---

## v3.1.0 2024-11-01

### New APIs versions
* Requires `instance-storage v10.0 or v11.0`

### Features
* Update instance-authority 6XX linking rules to include v, x, y, z subfields ([MODELINKS-252](https://folio-org.atlassian.net//browse/MODELINKS-252))
* Define $9 subfield definitions for MARC bibliographic records ([MODELINKS-255](https://folio-org.atlassian.net//browse/MODELINKS-255))
* Update `source-storage-source-records to v3.2` and rename permissions ([MODELINKS-257](https://folio-org.atlassian.net/browse/MODELINKS-257))

### Bug fixes
* Do not delete kafka topics if tenant collection topic feature is enabled ([MODELINKS-233](https://folio-org.atlassian.net/browse/MODELINKS-233))
* Add checking for Authority source file references for member tenant in ECS ([MODELINKS-227](https://issues.folio.org/browse/MODELINKS-227))
* Return only ids in response when idOnly=true ([MODELINKS-237](https://issues.folio.org/browse/MODELINKS-227))
* Fix totalRecords count when idOnly=true ([MODELINKS-239](https://issues.folio.org/browse/MODELINKS-239))
* Add parsing errors handling on bulk api ([MODELINKS-249](https://issues.folio.org/browse/MODELINKS-249))
* Persist failure info of authority-instance link update in authority data stat ([MODELINKS-115](https://issues.folio.org/browse/MODELINKS-115))

### Tech Dept
* Fix issue that causes repeated update of same entity with latest Hibernate versions ([MODELINKS-237](https://issues.folio.org/browse/MODELINKS-227))

## v3.0.0 2024-03-19
### Breaking changes
* Delete PUT endpoint from authority-source-files api([MODELINKS-161](https://issues.folio.org/browse/MODELINKS-161))
* Update authority-source-files PATCH endpoint body, add validations and optimistic locking([MODELINKS-160](https://issues.folio.org/browse/MODELINKS-160))

### New APIs versions
* Provides `authority-source-files v2.2`

### Features
* Implement Authority Archiving for deleted authorities ([MODELINKS-138](https://issues.folio.org/browse/MODELINKS-138))
* Add scheduled job to expire archive records with tenant-level retention policy ([MODELINKS-139](https://issues.folio.org/browse/MODELINKS-139))
* Update authority-source-files DELETE endpoint error message([MODELINKS-162](https://issues.folio.org/browse/MODELINKS-162))
* Update authority-source-files POST API request body and DB table schemas with new fields([MODELINKS-123](https://issues.folio.org/browse/MODELINKS-123))
* Change the AuthoritySourceType field type from String to Enum([MODELINKS-170](https://issues.folio.org/browse/MODELINKS-170))
* Prohibit update/delete of authority consortium shadow copy([MODELINKS-174](https://issues.folio.org/browse/MODELINKS-174))
* Prohibit authority source files creation from consortium member tenant([MODELINKS-174](https://issues.folio.org/browse/MODELINKS-174))
* Adjust /authority-storage/authorities endpoint to allow retrieving authorities archives and only IDs of records([MODELINKS-142](https://issues.folio.org/browse/MODELINKS-142))
* Propagate authority source files to member tenants([MODELINKS-175](https://issues.folio.org/browse/MODELINKS-175))
* Implement next hrid endpoint for authority source file([MODELINKS-122](https://issues.folio.org/browse/MODELINKS-122))
* Add protocol to base url for authority source files([MODELINKS-191](https://issues.folio.org/browse/MODELINKS-191))
* Make system user usage optional ([MODELINKS-150](https://issues.folio.org/browse/MODELINKS-150) and [MODROLESKC-24](https://issues.folio.org/browse/MODROLESKC-24))
* Propagate authority archives deletion to member tenants ([MODELINKS-195](https://issues.folio.org/browse/MODELINKS-195))
* Implement endpoint for bulk authorities upsert from external file ([MODELINKS-173](https://issues.folio.org/browse/MODELINKS-173))
* Add possibility to filter Authority records by (un)defined fields in Cql query ([MODELINKS-214](https://issues.folio.org/browse/MODELINKS-214))
* Set auto_linking_enabled in instance_authority_linking_rule for 6xx fields ([MODELINKS-220](https://folio-org.atlassian.net/browse/MODELINKS-220))
* Add Authority source file Kafka topic and publisher for update event ([MODELINKS-202](https://folio-org.atlassian.net/browse/MODELINKS-202))
* Extend authorities with additional fields for Advanced References Classification ([MODELINKS-248](https://issues.folio.org/browse/MODELINKS-248))
* Extend Authority with saft* fields having custom mapping ([MODELINKS-267](https://issues.folio.org/browse/MODELINKS-267))

### Bug fixes
* Fix secure setup of system users by default ([MODELINKS-135](https://issues.folio.org/browse/MODELINKS-135))
* Updating authority's source file field to null is failed ([MODELINKS-143](https://issues.folio.org/browse/MODELINKS-143))
* Failed to send update event if sourceFile is null ([MODELINKS-144](https://issues.folio.org/browse/MODELINKS-144))
* Remove foreign key for authority_data_stat ([MODELINKS-155](https://issues.folio.org/browse/MODELINKS-155))
* Fix empty links list propagation ([MODELINKS-166](https://issues.folio.org/browse/MODELINKS-166))
* Fix base url of authority file after linking ([MODELINKS-192](https://folio-org.atlassian.net/browse/MODELINKS-192))
* Fix authority source file sequence deletion ([MODELINKS-211](https://issues.folio.org/browse/MODELINKS-211))
* Fix authority source file prefix validation for PATCH request ([MODELINKS-208](https://folio-org.atlassian.net/browse/MODELINKS-208))
* Fix authority source file sequence start number update (([MODELINKS-212](https://issues.folio.org/browse/MODELINKS-212))
* Use generic topic name instead of creating new for each tenant ([MODELINKS-213](https://issues.folio.org/browse/MODELINKS-213))
* Fix modifying and deleting of source file referenced by authority of member tenant in ECS ([MODELINKS-217](https://issues.folio.org/browse/MODELINKS-217))
* Add new error code to handle authority source file deletion after authority deletion ([MODELINKS-210](https://issues.folio.org/browse/MODELINKS-210))
* Fix authority record update and `updatedByUserId` field assignment ([MODELINKS-219](https://issues.folio.org/browse/MODELINKS-219))
* Fix saving of Authority file with empty Base URL when another Authority file with empty Base URL already exists ([MODELINKS-216](https://issues.folio.org/browse/MODELINKS-216))
* Fix handling of authority heading type change update event ([MODELINKS-242](https://issues.folio.org/browse/MODELINKS-242))

### Tech Dept
* Create custom Mockito verifies for Hibernate entities ([MODELINKS-209](https://issues.folio.org/browse/MODELINKS-209))

### Dependencies
* Bump `spring-boot` from `3.1.5` to `3.2.3`
* Bump `folio-spring-support` from `7.2.0` to `8.1.0`
* Bump `folio-service-tools` from `3.1.0` to `4.0.0`
* Added `folio-s3-client` `2.1.0`
* Added `aws-sdk.s3` `2.25.12`
* Removed `hypersistence-utils`

---

## v2.0.0 2023-10-12
### Breaking changes
* Change '/links/authority/stats' endpoint path to '/links/stats/authority' ([MODELINKS-77](https://issues.folio.org/browse/MODELINKS-77))

### APIs versions
* Provides `instance-authority-links-statistics v2.0`
* Provides `instance-authority-links-suggestions v1.2`
* Provides `instance-authority-links v2.1`
* Provides `instance-authority-linking-rules v1.1`
* Provides `authority-storage 2.0`
* Provides `authority-source-files 1.0`
* Provides `authority-note-types 1.0`
* Removes `linked-bib-update-statistics v1.0`

### Features
* Remove field and subfields from links endpoint, use linking rule ([MODELINKS-47](https://issues.folio.org/browse/MODELINKS-47))
* Add PATCH and GET instance-authority linking rule endpoints ([MODELINKS-80](https://issues.folio.org/browse/MODELINKS-80))
* Extend GET /links/instances/{id} with link status, errorCause ([MODELINKS-68](https://issues.folio.org/browse/MODELINKS-68))
* Implement endpoint to suggest links for MARC-bibliographic record ([MODELINKS-82](https://issues.folio.org/browse/MODELINKS-82))
* Add possibility of matching by Authority id for links suggestions ([MODELINKS-113](https://issues.folio.org/browse/MODELINKS-113))
* Relocate Authority API and associated reference APIs ([MODELINKS-106](https://issues.folio.org/browse/MODELINKS-106))
* Add possibility of ignoring autoLinkingEnabled flag for links suggestions ([MODELINKS-113](https://issues.folio.org/browse/MODELINKS-114))
* Set not specified source file name in stats endpoint ([MODELINKS-65](https://issues.folio.org/browse/MODELINKS-65))
* Add PATCH and GET linking rule endpoints ([MODELINKS-80](https://issues.folio.org/browse/MODELINKS-80))
* Extend GET /links/instances/{id} with link status, errorCause ([MODELINKS-68](https://issues.folio.org/browse/MODELINKS-68))
* Add endpoint to suggest links for MARC-bibliographic record ([MODELINKS-82](https://issues.folio.org/browse/MODELINKS-82))
* Add flag to "/links-suggestions" endpoint to indicate which fields to use for suggestions ([MODELINKS-114](https://issues.folio.org/browse/MODELINKS-114))
* Implement authority propagation for member tenants ([MODELINKS-116](https://issues.folio.org/browse/MODELINKS-116))

## Bug fixes
* Return only authority stats that are related to actual authority ([MODELINKS-57](https://issues.folio.org/browse/MODELINKS-57), [MODELINKS-72](https://issues.folio.org/browse/MODELINKS-72))
* Updating authorSourceFile name from UUID to fileName CSV ([MODELINKS-59](https://issues.folio.org/browse/MODELINKS-59))
* Metadata generation is provided when startedByUser is deleted ([MODELINKS-64](https://issues.folio.org/browse/MODELINKS-64))
* Add users get permission to system-user ([MODELINKS-52](https://issues.folio.org/browse/MODELINKS-52))
* Decrease default instance batch size to fix 414 Request-URI Too Long ([MODELINKS-78](https://issues.folio.org/browse/MODELINKS-78))

### Tech Dept
* Upgrade folio-spring-base to v7.1.0 ([MODELINKS-99](https://issues.folio.org/browse/MODELINKS-99))
* Expose database parameters to environment variables ([MODELINKS-102](https://issues.folio.org/browse/MODELINKS-102))
* Change system-user lastname to "Automated linking update" ([MODELINKS-52](https://issues.folio.org/browse/MODELINKS-52))
* Refactor handling subfields in links ([MODELINKS-47](https://issues.folio.org/browse/MODELINKS-47))
* Delete Kafka topics on disabling module for tenant ([MODELINKS-87](https://issues.folio.org/browse/MODELINKS-87))
* Increase unit test code coverage for the module ([MODELINKS-130](https://issues.folio.org/browse/MODELINKS-130))
* Expose database parameters to environment variables

### Dependencies
Bump `folio-spring-base` from `6.0.1` to `7.2.0`
Bump `folio-service-tools` from `3.0.2` to `3.1.0`
Bump `spring-boot` from `3.0.2` to `3.1.4`
Bump `hypersistence-utils` from `3.2.0` to `3.5.3`
Bump `mapstruct` from `1.5.3.Final` to `1.5.5.Final`
Bump `marc4j` from `2.9.2` to `2.9.5`
Bump `maven-openapi-generator` from `6.2.1` to `7.0.1`

---

## v1.0.0 Released 2023-02-21
### APIs versions
* Provides `instance-authority-links v1.0`
* Provides `instance-authority-links-statistics v1.0`
* Provides `instance-authority-linking-rules v1.0`
* Requires `login v7.0`
* Requires `permissions v5.3`
* Requires `users v16.0`
* Requires `mapping-rules-provider v2.0`
* Requires `source-storage-source-records v3.1`
* Requires `authority-source-files v1.0`
* Requires `instance-storage v10.0`

### Features
* Create endpoint for saving instance-authority links ([MODELINKS-2](https://issues.folio.org/browse/MODELINKS-2))
* Create endpoint for retrieving instance-authority links ([MODELINKS-3](https://issues.folio.org/browse/MODELINKS-3))
* Create endpoint for retrieving total links number for authority IDs ([MODELINKS-8](https://issues.folio.org/browse/MODELINKS-8))
* Create endpoint for retrieving instance-authority linking links ([MODELINKS-24](https://issues.folio.org/browse/MODELINKS-24))
* Create endpoint for retrieving authority update statistics ([MODELINKS-34](https://issues.folio.org/browse/MODELINKS-34))
* Create endpoint for retrieving links statistics ([MODELINKS-35](https://issues.folio.org/browse/MODELINKS-35))
* Consume authority updates and trigger updates for linked instances ([MODELINKS-18](https://issues.folio.org/browse/MODELINKS-18))

### Dependencies
* Add `java` `17`
* Add `folio-spring-base` `6.0.1`
* Add `folio-service-tools` `3.0.0`
* Add `spring-boot` `3.0.2`
* Add `spring-kafka` `3.0.2`
* Add `hypersistence-utils` `3.2.0`
* Add `mapstruct` `1.5.3.Final`
* Add `lombok` `1.18.24`
* Add `marc4j` `2.9.2`
* Add `liquibase` `4.19.0`
* Add `testcontainers` `1.17.6`
* Add `wiremock` `2.27.2`
* Add `awaitility` `4.2.0`

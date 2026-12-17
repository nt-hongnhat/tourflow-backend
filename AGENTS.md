# Project Guidance

- This project uses the Java 25 toolchain, Spring Boot 4.2, and Gradle. Follow
  the existing Java and Gradle conventions; do not add dependencies without a
  clear need.
- Code is organized as a modular backend under `com.nthn.tourflowbackend`, with
  shared code in `common` and feature modules such as `booking`, `content`,
  `iam`, `inventory`, `location`, `profile`, and `tour`.
- Feature modules currently use DTO, entity, mapper, model, and repository
  packages. There are no application controllers, service implementations, or
  security configuration classes in the current source tree; do not invent these
  layers solely to satisfy a convention.
- Read the applicable guidance in `.aiassistant/rules/` before changing Java
  code. Keep changes scoped to the requested feature and preserve public APIs,
  business behavior, authentication behavior, and existing persistence mappings.
- `BaseAuditEntity` provides shared audit fields and the `deleted_at IS NULL`
  Hibernate restriction. Preserve its soft-delete semantics; do not add
  duplicate restrictions or modify schemas/migrations unless explicitly
  requested.
- Validate Java changes with `.\gradlew.bat compileJava`; run tests when
  applicable. The Spring context test requires the datasource and Liquibase
  environment variables referenced by `src/main/resources/application.yml`.
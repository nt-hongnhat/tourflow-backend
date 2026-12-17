---
apply: always
---

# Java Coding Standards

## Project conventions

- Target the Java 25 toolchain and the Spring Boot 4.2 / Gradle configuration
  already defined by the project.
- Keep code in the existing domain modules under `com.nthn.tourflowbackend`;
  place cross-cutting code in `common` only when it is genuinely shared.
- Mirror the existing module structure (`dto`, `entity`, `mapper`, `model`, and
  `repository`). Do not add a new architectural layer or dependency without a
  concrete requirement.
- Follow the surrounding file's formatting, naming, imports, and Lombok usage.
  Prefer clear names and focused methods over unnecessary abstractions.

## Spring boundaries

- When an HTTP controller is part of a feature, keep it focused on request
  validation and response mapping; delegate business operations rather than
  accessing persistence directly.
- Keep business rules and transaction boundaries in services when a service
  layer is part of the feature; keep repositories focused on persistence and
  preserve query semantics.
- Keep DTO/model contracts separate from entities and use the existing mapper
  conventions. Do not introduce controller or service classes solely to create
  operational log points.

## Implementation

- Keep each method focused and avoid duplicated business rules, excessive
  nesting, and unnecessary static utilities.
- Use constructor injection; follow the existing Lombok
  `@RequiredArgsConstructor` pattern where appropriate.
- Handle nullable inputs according to the existing API and update semantics. Do
  not silently replace managed entity references or clear relationships
  unintentionally.
- Preserve existing method signatures, model/API contracts, validation,
  authorization, and error semantics unless the task explicitly requires a
  change.
- Add tests proportional to behavior risk; do not weaken existing tests to
  obtain a passing result.
- Do not add generated CRUD operations, dependencies, migrations, or unrelated
  refactors without a demonstrated need.
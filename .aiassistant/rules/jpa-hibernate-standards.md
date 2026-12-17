---
apply: always
---

# JPA and Hibernate Standards

## Mappings and fetch behavior

- Preserve existing entity fields, database column names, owning sides, foreign
  keys, transaction behavior, and schema. Do not generate migrations unless
  explicitly requested.
- Keep bidirectional mappings consistent: an inverse collection must use
  `mappedBy` for the exact owning-side field. Avoid duplicate mappings and
  unnecessary join tables.
- Prefer lazy loading for collections and use the project's established fetch
  strategy for other associations. Do not change fetch behavior casually or
  access lazy collections during routine logging/model conversion.
- Do not introduce cascades, `CascadeType.REMOVE`, or `orphanRemoval` without a
  clear domain lifecycle requirement.

## Entity and model boundaries

- Preserve the existing separation between JPA entities, model interfaces, DTOs,
  and MapStruct mappers. Use existing identifier-based mapping/reference
  patterns and avoid unnecessary entity loading.
- Do not expose entity relationships or lazy collections to REST/API models
  automatically. Keep bidirectional mapping from causing recursion in
  serialization, `toString`, `equals`, or `hashCode`; exclude relationships from
  generated string/equality methods as appropriate.
- Do not alter managed relationships or clear collections unintentionally during
  updates. Keep collection updates aligned with explicit business rules.

## Auditing and soft delete

- `BaseAuditEntity` supplies shared audit fields and
  `@SQLRestriction("deleted_at IS NULL")`. Preserve this inherited restriction
  and the existing soft-delete workflow; do not add duplicate restrictions or
  physically delete records as a substitute.
- Do not add soft-delete annotations to entities without the corresponding
  schema support. Keep audit logging limited to safe identifiers and avoid
  exposing deleted entity contents.
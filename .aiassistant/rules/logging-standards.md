---
apply: always
---

# Logging Standards

## Framework and style

- Use the project's SLF4J API and existing Lombok `@Slf4j` convention; do not
  introduce another logging framework.
- Write messages in English and use parameterized `{}` placeholders. Avoid
  string concatenation and logging routine getters, setters, or repository
  operations.
- Add a log only when it provides operational or diagnostic value. Keep event
  descriptions consistent and include the affected internal resource when
  useful.

## Safe content

- Never log passwords, tokens, credentials, secrets, or sensitive personal
  information. Do not log full request/response bodies or entire entities.
- Prefer entity type and internal identifier over object `toString()` output;
  this also avoids exposing fields and triggering lazy relationship access.
- Preserve request correlation/tracing mechanisms if introduced; do not create a
  competing mechanism.

## Levels and exception handling

- Use `DEBUG` for actionable diagnostic detail, `INFO` for significant
  successful state transitions, `WARN` for unexpected but handled conditions,
  and `ERROR` for failures handled at an appropriate boundary. Reserve `TRACE`
  for narrowly useful deep diagnostics.
- Include a throwable when the handling boundary needs its stack trace. Avoid
  logging the same exception at multiple layers, swallowing exceptions, or
  emitting repeated warnings for routine conditions.
- Repositories should not log normal database reads/writes. Add logs to
  controllers, services, integrations, jobs, or asynchronous flows only when
  those components exist and an operational event warrants it.
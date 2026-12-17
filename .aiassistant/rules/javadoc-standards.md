---
apply: always
---

# JavaDoc Standards

- Write JavaDoc in clear, professional English and preserve useful existing
  documentation.
- Document public types and methods when their responsibility, contract, side
  effects, or domain behavior is not self-evident. Prioritize public extension
  points, business-critical operations, security behavior, and non-obvious
  repository queries.
- Explain observable behavior and important constraints rather than restating a
  symbol name or narrating implementation details.
- For documented methods, keep `@param`, `@return`, and `@throws` tags accurate
  and limited to relevant contract details. Mention transactional or other
  material side effects where applicable.
- Keep class documentation focused on role and architectural constraints. Do not
  add boilerplate JavaDoc to trivial accessors, generated methods, or obvious
  DTO fields.
- Correct inaccurate documentation when encountered; comments must describe the
  actual behavior, including incomplete behavior when relevant.
# Java and Spring

Graybeard's Java skill targets Java 21, Spring Boot, and Maven, while asking the agent to respect versions and patterns actually configured in the project.

## Explicit types and cohesive files

Use explicit local types instead of `var` in new or modified code. Put records, DTOs, and enums in their own files, close to the domain or use case that owns them.

```java
PaginatedResponse<UsersData> response = service.list(limit, offset);
```

Keep configuration grouped by feature with `@ConfigurationProperties`; validate required values so invalid configuration fails early. Use named SQL parameters and existing framework clients where the project already follows those choices. Do not add layers, dependencies, factories, or interfaces without a concrete need.

## Java tests

Graybeard's convention is JUnit 5, Mockito, and AssertJ when already available, with descriptive `given..._when..._then...` names. Integration tests are appropriate for persistence, atomicity, and cross-layer behavior.

## References

- Oracle, [Java Language Specification, Java SE 21](https://docs.oracle.com/javase/specs/jls/se21/html/index.html) — language behavior and type system.
- Spring, [Externalized Configuration](https://docs.spring.io/spring-boot/reference/features/external-config.html) — configuration sources and binding in Spring Boot.
- Spring, [JDBC access](https://docs.spring.io/spring-framework/reference/data-access/jdbc/core.html) — JDBC abstractions and parameterized access.

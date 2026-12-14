# Security and errors

Failures should remain visible as failures, and responses and logs should contain only information that is safe to expose.

## Keep errors useful and stable

Separate expected business rejections from technical failures. Preserve stable error codes and avoid returning raw exception messages. For equivalent authentication rejections, keep externally observable responses consistent when the contract requires it, reducing account-enumeration signals.

```text
Good: INVALID_CREDENTIALS + generic client message
Avoid: “No account exists for alice@example.com”
```

## Protect secrets

Never print passwords, tokens, keys, or sensitive exception contents. Log the cause with safe context and redact sensitive values. A decoded JWT is not proof that its signature is valid.

## References

- OWASP, [Authentication Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/Authentication_Cheat_Sheet.html) — generic authentication responses and account enumeration.
- OWASP, [Logging Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/Logging_Cheat_Sheet.html) — sensitive data and safe logging practices.
- IETF, [RFC 6750: OAuth 2.0 Bearer Token Usage](https://www.rfc-editor.org/rfc/rfc6750.html) — protecting bearer tokens in transit and use.

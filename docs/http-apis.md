# HTTP APIs

An API contract should make the operation, inputs, success shape, and failure shape predictable. Graybeard asks agents to inspect existing routes and consumers before changing a contract; compatibility is a product decision.

## Resource-oriented routes

Use HTTP methods according to the operation and put filters or pagination in query parameters. Keep paths resource-oriented when that matches the established API.

```http
GET /users?limit=10&offset=0&orderBy=name&orientation=ASC
```

This is an example of Graybeard's preferred list request, not a universal mandate for all APIs.

## Paginated response

Graybeard's backend convention returns a named collection under `data` and pagination metadata alongside it. Empty results still have the same structure.

```json
{
  "data": { "users": [{ "id": "u-17", "name": "Ada" }] },
  "pagination": {
    "limit": 10,
    "offset": 0,
    "hasNextPage": true,
    "ordering": { "field": "name", "orientation": "ASC" }
  }
}
```

An item lookup uses `data` with a singular resource name and no pagination. Graybeard's list convention uses a bounded `limit + 1` query to determine `hasNextPage`, rather than a separate count query. Keep stable ordering so adjacent pages do not drift unnecessarily.

## Error response

In the convention, success omits `errors`; a failure contains errors and omits success data and pagination:

```json
{ "errors": [{ "code": "INVALID_LIST_PARAMETERS", "message": "Parâmetros de listagem inválidos" }] }
```

Error codes should remain stable for clients. Messages must not expose secrets or exception internals. The response language is a Graybeard convention for the application, not a requirement of HTTP.

## References

- IETF, [RFC 9110: HTTP Semantics](https://www.rfc-editor.org/rfc/rfc9110.html) — method semantics and HTTP behavior.
- Microsoft, [API Design](https://learn.microsoft.com/en-us/azure/architecture/best-practices/api-design) — resource-oriented API design and pagination considerations.
- Zalando, [RESTful API and Event Guidelines](https://opensource.zalando.com/restful-api-guidelines/) — practical API conventions, including pagination and errors.

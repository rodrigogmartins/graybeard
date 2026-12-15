---
name: backend
description: Language-independent backend standards - transport/cross/domain organization, HTTP contracts (routes, PaginatedResponse, ItemResponse, error envelopes, batches), security and manual exploration. Use when designing, implementing or reviewing server code, APIs or messaging.
---

# Backend guidelines

They complement the general instructions and the language and project instructions.

## Organization

- Identify the architecture the project uses from its docs and code. Do not assume or impose Clean Architecture, MVC or any other model; record the model and the relevant boundaries in the project's own instructions once they are defined.
- Keep `transport` for HTTP or message input and output and `cross` for integrations and cross-cutting features. Specific repositories and clients may stay in the domain or use case that owns them; do not move infrastructure or change architecture just to standardize names.
- Organize adapters as `transport/<protocol>/<domain>/<use-case>`, such as `transport/api/users/login` or `transport/messaging/users/registration`. Keep each controller and listener focused on one use case; if an existing adapter groups independent actions, split it into its own adapters without changing routes, message formats or behavior. Keep types exclusive to a use case next to it and shared types in the smallest domain package that serves them.

## HTTP contracts

- Before creating or changing routes, check the story and the existing contracts. Put the resource identifier in the path when the operation targets a specific resource; use query parameters for filters and pagination and the body for the operation's data.
- Prefer resource-oriented paths, without needless verbs, and consistent HTTP methods: `GET` to read, `POST` to create or assign and `DELETE` to remove. Batch operations may take a list in the body; do not assume a batch `DELETE` needs no body.
- Do not replace existing routes or keep aliases automatically: confirm compatibility and consumers before changing contracts. Do not invent rules or response formats from example URLs.
- In batches, make explicit the per-item results, the identifiers of the failures, counts, idempotency and the behavior when every item fails. Tell the total processed successfully apart from the changes actually made and from the count of persisted records.
- In listings and counts, define explicitly the filters, pagination and handling of inactive or soft-deleted records, plus the effect of related entities' status. Update the affected tests, docs and calls when the contract changes.
- Do not anticipate filters, sort fields or parameters the requirement does not ask for.
- HTTP listings use `PaginatedResponse<T>`: typed `data` named after the collection and `pagination` at the root (`limit`, `offset`, `hasNextPage`, `ordering`), required on success even when empty. Limit 1 to 50, default 10; non-negative offset, default 0; query `limit + 1`, no `COUNT`. Accept optional `orderBy` and `orientation` (`ASC` or `DESC`), validate `orderBy` against an allow-list specific to the route, with only the fields the requirement asks for (no requirement, a single stable default field), and return the effective ordering in `pagination.ordering` (`field`, `orientation`). Keep default orderings, stable tie-breakers and consistent comparison semantics; order statuses by stable codes and do not use nested collections' data to order the outer paginated item.
- Single-entity reads use `ItemResponse<T>`, without pagination, with typed `data` holding the item's name (for example, `user`). Do not apply envelopes to external protocols or command results without a specific requirement.
- In envelopes, success omits `errors`; failure returns only `errors: [{code, message}]`, omitting `data` and `pagination`. Keep codes stable and write messages in the project's language, without exposing sensitive exception content. Pass these rules on to delegated agents.

## Errors and security

- Write authored responses and logs in the project's language, keep error codes and formats stable and never log passwords, tokens, keys or other secrets.
- In authentication flows, avoid user enumeration: when the contract defines a generic response, keep status and body identical across equivalent refusals and log the cause without sensitive data.

## Manual exploration and asynchronous flows

- Every feature created or changed keeps supporting manual exploration of the use case: reproducible setup with synthetic data isolated per run, step-by-step calls and a short script with expected results and observable evidence. Reuse the project's existing docs and setup tools.
- In asynchronous flows, handing off to a queue does not prove the processing finished. Poll for the expected condition with a bounded timeout and an explicit error, not fixed sleeps as proof of success.

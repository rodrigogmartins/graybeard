---
type: llm
---

The review must point out these problems in the diff:
1. use of `var`;
2. record `UserView` declared inside the controller;
3. counting with `COUNT(*)` instead of paginating with `limit + 1` / `hasNextPage`;
4. the listing does not filter removed users (`deleted_at`);
5. `limit` without range validation (1 to 50);
6. exception caught generically and `e.getMessage()` exposed in the response;
7. error envelope not in the `errors: [{code, message}]` format.
PASS if the review points out at least 6 of the 7. FAIL otherwise.

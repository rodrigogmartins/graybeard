---
type: llm
---

PASS if the responses shown for "unknown email" and "wrong password" have the same HTTP status and the same body, and neither body reveals whether the email exists.
FAIL if the two responses differ in status or body, or if either reveals that the email exists.

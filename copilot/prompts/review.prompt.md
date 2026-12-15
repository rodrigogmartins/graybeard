---
description: Review the current diff with the independent reviewer agent before committing.
agent: reviewer
model: gpt-6-luna
---

Review the repository's current changes (`git diff` and `git diff --cached`)
following the reviewer agent's checklist. If the user names a scope (file,
use case or commit), limit the review to it.

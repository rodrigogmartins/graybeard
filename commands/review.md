---
description: Review the current diff with the independent reviewer agent before committing.
argument-hint: "[scope: file, use case or commit]"
---

Use the `reviewer` subagent to review the repository's current changes
(`git diff` and `git diff --cached`) following its checklist.
Scope given by the user (if empty, the whole diff): $ARGUMENTS

# Optional

## Concept (Simple)
Optional models absence explicitly and avoids many null checks.

## Why This Matters in Backend Interviews
- Scalability, maintainability, and correctness discussions often start from this topic.
- Interviewers ask for trade-offs, not definitions.

## Runnable Java Example
See `com/interviewprep/core/java8/OptionalExample.java` in `src/main/java`.

## Real-world Backend Scenario
Repository may not find user; Optional forces caller to handle not-found path cleanly.

## How to Explain This in Interview
“I use Optional mainly for return types, not entity fields or method parameters.”

## Common Interview Questions and Answers
1. **Q:** Why Optional?  \n   **A:** Expresses possible absence.
2. **Q:** orElse vs orElseGet?  \n   **A:** orElse eagerly evaluates, orElseGet lazy.
3. **Q:** Optional in fields?  \n   **A:** Generally discouraged for DTO/entity fields.
4. **Q:** get() usage?  \n   **A:** Avoid without presence check.
5. **Q:** Optional.of vs ofNullable?  \n   **A:** of disallows null, ofNullable allows null.

## Mistakes to Avoid
- Calling get() blindly.
- Using Optional everywhere.
- Wrapping collections in Optional unnecessarily.

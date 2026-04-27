# Exception Handling

## Concept (Simple)
Exceptions separate error flow from business flow and improve resilience.

## Why This Matters in Backend Interviews
- Scalability, maintainability, and correctness discussions often start from this topic.
- Interviewers ask for trade-offs, not definitions.

## Runnable Java Example
See `com/interviewprep/core/exceptionhandling/ExceptionHandlingExample.java` in `src/main/java`.

## Real-world Backend Scenario
Global API layer maps business exceptions to proper HTTP statuses and sanitized responses.

## How to Explain This in Interview
“I throw domain-specific exceptions, avoid swallowing exceptions, and preserve root cause.”

## Common Interview Questions and Answers
1. **Q:** Checked vs unchecked?  \n   **A:** Checked for recoverable scenarios, unchecked for programming/business rule violations.
2. **Q:** Why custom exception?  \n   **A:** Express domain intent clearly.
3. **Q:** Best practice for logging?  \n   **A:** Log once at boundary with context.
4. **Q:** finally use-case?  \n   **A:** Resource cleanup.
5. **Q:** Throw vs throws?  \n   **A:** throw raises instance; throws declares possible exceptions.

## Mistakes to Avoid
- Empty catch blocks.
- Throwing generic Exception.
- Leaking sensitive details in error messages.

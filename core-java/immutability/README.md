# Immutability

## Concept (Simple)
Immutable objects cannot change after creation, simplifying thread safety.

## Why This Matters in Backend Interviews
- Scalability, maintainability, and correctness discussions often start from this topic.
- Interviewers ask for trade-offs, not definitions.

## Runnable Java Example
See `com/interviewprep/core/immutability/ImmutabilityExample.java` in `src/main/java`.

## Real-world Backend Scenario
Money/value objects in billing domain are immutable to prevent accidental mutation bugs.

## How to Explain This in Interview
“I create final fields, no setters, defensive copies for mutable inputs/outputs.”

## Common Interview Questions and Answers
1. **Q:** Benefits of immutability?  \n   **A:** Thread safety and predictability.
2. **Q:** How to make immutable class?  \n   **A:** final class, final fields, no setters, defensive copy.
3. **Q:** Is String immutable?  \n   **A:** Yes.
4. **Q:** Immutable vs unmodifiable?  \n   **A:** Unmodifiable may still reflect underlying changes.
5. **Q:** Builder and immutability?  \n   **A:** Builder helps construct immutable objects flexibly.

## Mistakes to Avoid
- Returning internal mutable references.
- Non-final fields in supposed immutable class.
- Shallow copy mistakes.

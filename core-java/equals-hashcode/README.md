# equals() and hashCode()

## Concept (Simple)
These methods define logical equality and hashing behavior in collections.

## Why This Matters in Backend Interviews
- Scalability, maintainability, and correctness discussions often start from this topic.
- Interviewers ask for trade-offs, not definitions.

## Runnable Java Example
See `com/interviewprep/core/equalshashcode/EqualsHashCodeExample.java` in `src/main/java`.

## Real-world Backend Scenario
Caching user sessions by UserKey fails if hashCode changes after insertion.

## How to Explain This in Interview
“Equal objects must have same hashCode; inconsistent implementations break HashMap/HashSet behavior.”

## Common Interview Questions and Answers
1. **Q:** Contract rule?  \n   **A:** If equals true, hashCode must be same.
2. **Q:** Can unequal have same hash?  \n   **A:** Yes, collision allowed.
3. **Q:** Why override both?  \n   **A:** To maintain collection correctness.
4. **Q:** What if key mutable?  \n   **A:** Lookup/remove may fail.
5. **Q:** Objects.hash performance?  \n   **A:** Convenient but slight overhead; acceptable mostly.

## Mistakes to Avoid
- Overriding only equals or only hashCode.
- Using mutable fields in equality.
- Using == for logical equality.

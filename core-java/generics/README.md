# Generics

## Concept (Simple)
Generics provide compile-time type safety and remove casts.

## Why This Matters in Backend Interviews
- Scalability, maintainability, and correctness discussions often start from this topic.
- Interviewers ask for trade-offs, not definitions.

## Runnable Java Example
See `com/interviewprep/core/generics/GenericsExample.java` in `src/main/java`.

## Real-world Backend Scenario
Repository abstraction returns typed entities, reducing runtime ClassCastException.

## How to Explain This in Interview
“I discuss bounded generics, PECS (Producer Extends Consumer Super), and type erasure.”

## Common Interview Questions and Answers
1. **Q:** Why generics?  \n   **A:** Type safety and readability.
2. **Q:** What is type erasure?  \n   **A:** Generic type info removed at runtime for backward compatibility.
3. **Q:** ? extends vs ? super?  \n   **A:** extends for reading, super for writing.
4. **Q:** Can primitive be generic type?  \n   **A:** No, use wrapper types.
5. **Q:** What is raw type issue?  \n   **A:** Loses type safety.

## Mistakes to Avoid
- Using raw collections.
- Incorrect wildcard bounds.
- Expecting runtime generic type availability.

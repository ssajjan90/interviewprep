# OOP + SOLID

## Concept (Simple)
OOP models real entities and behavior. SOLID keeps code extensible and testable.

## Why This Matters in Backend Interviews
- Scalability, maintainability, and correctness discussions often start from this topic.
- Interviewers ask for trade-offs, not definitions.

## Runnable Java Example
See `com/interviewprep/core/oop/OOPConceptsExample.java` in `src/main/java`.

## Real-world Backend Scenario
Payment gateway integration: use interfaces and strategy-like polymorphism so adding UPI/Card/Wallet does not break old code.

## How to Explain This in Interview
“I use encapsulation to protect invariants, abstraction for contracts, inheritance carefully, and polymorphism to remove if-else chains.”

## Common Interview Questions and Answers
1. **Q:** What is polymorphism?  \n   **A:** Same interface, different implementation at runtime.
2. **Q:** Inheritance vs composition?  \n   **A:** Prefer composition for flexibility and low coupling.
3. **Q:** What is abstraction?  \n   **A:** Expose what, hide how.
4. **Q:** How does SOLID help?  \n   **A:** Reduces change impact and improves testability.
5. **Q:** What is LSP?  \n   **A:** Subtypes must be safely substitutable.

## Mistakes to Avoid
- Using inheritance where composition is better.
- Violating SRP with god classes.
- Tight coupling to concrete classes.

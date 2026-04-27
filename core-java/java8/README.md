# Java 8 Features

## Concept (Simple)
Java 8 introduced functional-style programming with lambdas, streams, and functional interfaces.

## Why This Matters in Backend Interviews
- Scalability, maintainability, and correctness discussions often start from this topic.
- Interviewers ask for trade-offs, not definitions.

## Runnable Java Example
See `com/interviewprep/core/java8/Java8FeaturesExample.java` in `src/main/java`.

## Real-world Backend Scenario
Filtering transactions, transforming DTOs, and async workflows become cleaner with streams and lambdas.

## How to Explain This in Interview
“I use lambdas for behavior passing, streams for data pipelines, and method references for readability.”

## Common Interview Questions and Answers
1. **Q:** What is functional interface?  \n   **A:** Exactly one abstract method.
2. **Q:** Lambda vs anonymous class?  \n   **A:** Lambda is concise and supports functional style.
3. **Q:** Method reference types?  \n   **A:** Static, bound instance, unbound instance, constructor.
4. **Q:** Default methods why?  \n   **A:** Evolve interfaces without breaking implementations.
5. **Q:** Stream benefits?  \n   **A:** Declarative operations and easy parallelization.

## Mistakes to Avoid
- Overusing streams for complex imperative logic.
- Ignoring Optional anti-patterns.
- Using parallel streams blindly.

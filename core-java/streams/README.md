# Streams API

## Concept (Simple)
Streams allow declarative data processing pipelines.

## Why This Matters in Backend Interviews
- Scalability, maintainability, and correctness discussions often start from this topic.
- Interviewers ask for trade-offs, not definitions.

## Runnable Java Example
See `com/interviewprep/core/java8/StreamsExample.java` in `src/main/java`.

## Real-world Backend Scenario
Analytics endpoint aggregates order totals using filter-map-reduce pipeline.

## How to Explain This in Interview
“I explain lazy evaluation, intermediate vs terminal operations, and side-effect caution.”

## Common Interview Questions and Answers
1. **Q:** Stream vs collection?  \n   **A:** Collection stores data, stream processes data.
2. **Q:** What is lazy in streams?  \n   **A:** Intermediate ops execute only at terminal op.
3. **Q:** map vs flatMap?  \n   **A:** map one-to-one, flatMap one-to-many flattening.
4. **Q:** parallel stream caution?  \n   **A:** Can hurt performance for small tasks/shared state.
5. **Q:** What is collector?  \n   **A:** Mutable reduction strategy.

## Mistakes to Avoid
- Stateful side effects in map/filter.
- Overusing parallel streams.
- Ignoring readability.

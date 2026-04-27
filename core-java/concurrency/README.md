# Concurrency Utilities

## Concept (Simple)
Java concurrency APIs provide safer abstractions than manual thread management.

## Why This Matters in Backend Interviews
- Scalability, maintainability, and correctness discussions often start from this topic.
- Interviewers ask for trade-offs, not definitions.

## Runnable Java Example
See `com/interviewprep/core/concurrency/CompletableFutureExample.java` in `src/main/java`.

## Real-world Backend Scenario
Batch job executes independent tasks using ExecutorService and aggregates via CompletableFuture.

## How to Explain This in Interview
“I prefer higher-level concurrency utilities before low-level wait/notify.”

## Common Interview Questions and Answers
1. **Q:** ExecutorService benefit?  \n   **A:** Thread reuse and lifecycle management.
2. **Q:** Future limitation?  \n   **A:** Blocking and no composition.
3. **Q:** CompletableFuture advantage?  \n   **A:** Non-blocking composition chains.
4. **Q:** volatile meaning?  \n   **A:** Visibility guarantee across threads.
5. **Q:** ReentrantLock use-case?  \n   **A:** Advanced lock control like tryLock and fairness.

## Mistakes to Avoid
- Not shutting down executors.
- Using synchronized everywhere without design.
- Assuming volatile makes operations atomic.

# Garbage Collection Basics

## Concept (Simple)
GC automatically reclaims unreachable objects to reduce manual memory bugs.

## Why This Matters in Backend Interviews
- Scalability, maintainability, and correctness discussions often start from this topic.
- Interviewers ask for trade-offs, not definitions.

## Runnable Java Example
See `com/interviewprep/core/jvm/GarbageCollectionExample.java` in `src/main/java`.

## Real-world Backend Scenario
High allocation rate endpoint caused GC pauses; tuning and object reuse reduced latency spikes.

## How to Explain This in Interview
“I explain young vs old generation, minor vs major GC, and pause-time trade-offs.”

## Common Interview Questions and Answers
1. **Q:** When object eligible for GC?  \n   **A:** When unreachable from GC roots.
2. **Q:** Minor vs major GC?  \n   **A:** Young gen vs old gen collection.
3. **Q:** Can we force GC?  \n   **A:** System.gc is only a hint.
4. **Q:** What is stop-the-world?  \n   **A:** Application threads paused during GC phase.
5. **Q:** How to reduce GC pressure?  \n   **A:** Reduce allocations and object churn.

## Mistakes to Avoid
- Calling System.gc repeatedly.
- Creating unnecessary temporary objects.
- Ignoring GC logs/metrics.

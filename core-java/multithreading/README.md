# Multithreading Basics

## Concept (Simple)
Multiple threads improve throughput for IO-bound backend workloads.

## Why This Matters in Backend Interviews
- Scalability, maintainability, and correctness discussions often start from this topic.
- Interviewers ask for trade-offs, not definitions.

## Runnable Java Example
See `com/interviewprep/core/concurrency/MultithreadingBasicsExample.java` in `src/main/java`.

## Real-world Backend Scenario
Processing multiple incoming requests concurrently in a server thread pool.

## How to Explain This in Interview
“Thread lifecycle, safe shared state, and task-based execution are critical interview points.”

## Common Interview Questions and Answers
1. **Q:** Thread states?  \n   **A:** NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING, TERMINATED.
2. **Q:** start vs run?  \n   **A:** start creates new thread, run executes in current thread.
3. **Q:** Runnable vs Thread?  \n   **A:** Prefer Runnable for separation of task and execution.
4. **Q:** What is race condition?  \n   **A:** Incorrect result due to unsynchronized shared state.
5. **Q:** How to stop thread?  \n   **A:** Use interruption protocol.

## Mistakes to Avoid
- Creating excessive raw threads.
- Ignoring interruption handling.
- Unsafely sharing mutable state.

# JVM Architecture + Memory

## Concept (Simple)
JVM loads classes, executes bytecode, and manages memory/runtime services.

## Why This Matters in Backend Interviews
- Scalability, maintainability, and correctness discussions often start from this topic.
- Interviewers ask for trade-offs, not definitions.

## Runnable Java Example
See `com/interviewprep/core/jvm/JvmMemoryExample.java` in `src/main/java`.

## Real-world Backend Scenario
Memory leak investigation in long-running backend service using heap dump and profiling.

## How to Explain This in Interview
“I explain class loader, runtime memory areas, and impact on performance/OOM.”

## Common Interview Questions and Answers
1. **Q:** Stack vs Heap?  \n   **A:** Stack for frames/local vars, heap for objects.
2. **Q:** What causes StackOverflowError?  \n   **A:** Deep/unbounded recursion.
3. **Q:** What causes OutOfMemoryError?  \n   **A:** Heap/metaspace exhaustion.
4. **Q:** JMM basics?  \n   **A:** Defines visibility/order guarantees across threads.
5. **Q:** What is happens-before?  \n   **A:** Ordering rule guaranteeing visibility.

## Mistakes to Avoid
- Confusing JVM memory areas.
- Ignoring object retention references.
- No JVM flags awareness in production.

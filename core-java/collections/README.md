# Collections

## Concept (Simple)
Collections manage groups of objects with different performance and ordering properties.

## Why This Matters in Backend Interviews
- Scalability, maintainability, and correctness discussions often start from this topic.
- Interviewers ask for trade-offs, not definitions.

## Runnable Java Example
See `com/interviewprep/core/collections/CollectionsInterviewExamples.java` in `src/main/java`.

## Real-world Backend Scenario
Order service caches product IDs in HashMap, active sessions in ConcurrentHashMap, and sorted reports in TreeSet.

## How to Explain This in Interview
“I choose collection types by access pattern: read/write frequency, ordering, duplicates, thread-safety.”

## Common Interview Questions and Answers
1. **Q:** How HashMap works?  \n   **A:** Bucket index from hash, collision via list/tree.
2. **Q:** ArrayList vs LinkedList?  \n   **A:** ArrayList better cache locality; LinkedList better middle insertions but costly traversal.
3. **Q:** HashSet vs TreeSet?  \n   **A:** HashSet unordered O(1) avg; TreeSet sorted O(log n).
4. **Q:** What is fail-fast?  \n   **A:** Iterator throws ConcurrentModificationException on structural modification.
5. **Q:** Why ConcurrentHashMap?  \n   **A:** Thread-safe concurrent access with segmented/bucket-level locking in modern implementation.

## Mistakes to Avoid
- Using LinkedList without need.
- Mutating keys used in HashMap.
- Ignoring concurrent collection needs.

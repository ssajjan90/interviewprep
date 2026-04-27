# Serialization

## Concept (Simple)
Serialization converts object state to byte stream for transport/persistence.

## Why This Matters in Backend Interviews
- Scalability, maintainability, and correctness discussions often start from this topic.
- Interviewers ask for trade-offs, not definitions.

## Runnable Java Example
See `com/interviewprep/core/serialization/SerializationExample.java` in `src/main/java`.

## Real-world Backend Scenario
Distributed cache stores serialized session objects between nodes.

## How to Explain This in Interview
“I discuss serialVersionUID, compatibility, and why JSON/protobuf are often preferred externally.”

## Common Interview Questions and Answers
1. **Q:** What is Serializable?  \n   **A:** Marker interface enabling Java object serialization.
2. **Q:** Why serialVersionUID?  \n   **A:** Version control for deserialization compatibility.
3. **Q:** transient keyword?  \n   **A:** Exclude field from serialization.
4. **Q:** Security concern?  \n   **A:** Deserialization can be exploited with untrusted input.
5. **Q:** Alternative to Java serialization?  \n   **A:** JSON, protobuf, avro, etc.

## Mistakes to Avoid
- Deserializing untrusted data.
- Forgetting serialVersionUID.
- Serializing large object graphs unnecessarily.

# Java Interview Preparation Repository (Phase 1)

This repository is focused on **Core Java + Design Patterns** for backend interview preparation.

## Phase Scope
- ✅ Core Java fundamentals to concurrency
- ✅ GoF Design Patterns with backend use-cases
- ❌ Spring Boot (next phase)
- ❌ Microservices (next phase)
- ❌ Kafka (next phase)

## Repository Structure
- `core-java/` – topic-wise notes
- `design-patterns/` – pattern-wise notes
- `src/main/java/` – runnable Java 17 examples
- `ROADMAP.md` – learning roadmap
- `STUDY_PLAN_15_DAYS.md` – practical 15-day plan
- `CHEAT_SHEET.md` – quick revision points
- `TOP_INTERVIEW_QUESTIONS.md` – high-frequency Q&A

## How to Run Examples
```bash
mvn clean compile
mvn -q exec:java -Dexec.mainClass=com.interviewprep.core.oop.OOPConceptsExample
mvn -q exec:java -Dexec.mainClass=com.interviewprep.patterns.creational.singleton.SingletonExample
```

## Suggested Study Order
1. OOP + SOLID
2. Collections + equals/hashCode + generics
3. JVM memory + GC + exceptions + immutability + serialization
4. Java 8 features + streams + optional
5. Threads + concurrency + synchronization patterns
6. Design patterns (Creational → Structural → Behavioral)

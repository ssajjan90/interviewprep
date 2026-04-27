# Quick Revision Cheat Sheet

## Core Java
- `equals()` and `hashCode()` must be consistent.
- Prefer interfaces over concrete implementations (`List`, `Map`, `Set`).
- `String` is immutable; `StringBuilder` is mutable and faster for single-thread concatenation.
- `HashMap` average O(1), worst-case O(log n) in modern tree-bin collisions.
- `ConcurrentHashMap` does not allow `null` keys/values.
- `volatile` = visibility, not atomicity.
- `synchronized` gives mutual exclusion + happens-before semantics.
- `CompletableFuture` is better for async pipelines than raw `Future`.

## Design Patterns
- Singleton: one shared instance.
- Factory: object creation delegation.
- Builder: readable object construction.
- Adapter: convert incompatible interfaces.
- Decorator: runtime behavior extension.
- Facade: simplified API over complex subsystem.
- Proxy: controlled access.
- Strategy: interchangeable algorithms.
- Observer: event notification.
- Command: encapsulate action request.

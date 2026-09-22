# Campus Parking Management

A running case study in Java 25 and C# 14 / .NET 10, illustrating
encapsulation, abstraction, inheritance, polymorphism, SOLID, composition
over inheritance, and the Strategy, Observer, State and Command patterns.

## Layout

- `New/code/java/` — Maven project (Java 25, JUnit 6)
- `New/code/csharp/` — .NET 10 solution (C# 14, NUnit 4)
- `New/code/diagrams/` — Mermaid / PlantUML diagrams

Each language also has an `antipatterns` package/project: deliberately poor
designs, kept compiling and under test, used to show what each principle or
pattern actually fixes.

## Building and testing

**C#**

```
cd New/code/csharp
dotnet test
```

**Java** (requires JDK 25 and Maven)

```
cd New/code/java
mvn test
```

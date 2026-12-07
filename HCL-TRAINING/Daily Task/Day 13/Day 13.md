# Day 13 – Functional Programming

## Learning Objectives
- Lambda expressions
- Functional interfaces
- Predicate, Function, Consumer and Supplier
- Predicate composition: `and()`, `or()`, `negate()`
- Function composition: `andThen()`, `compose()`
- Method references
- Custom `@FunctionalInterface`
- Effectively-final variable capture
- Streams API
- Intermediate and terminal operations
- Collectors API
- Parallel streams

## Practical Exercise 1: Product Filter Engine

**File:** `FilterEngine.java`

Implemented:
- Product filtering using composed Predicates
- Product transformation using Function
- Product printing using Consumer
- Default product creation using Supplier
- Custom ProductValidator interface
- Four types of method references
- Effectively-final variable capture

## Practical Exercise 2: Patient Strategy Demo

**File:** `ProductStrategyDemo.java`

Implemented:
- Active patient filtering
- Adult patient filtering
- Senior patient filtering
- Custom PatientStrategy functional interface
- Lambda-based strategy implementations

## Practical Exercise 3: Streams API

**File:** `FilterEngine.java`

Implemented:
- Stream creation using `stream()` and `Stream.of()`
- Intermediate operations: `filter()`, `map()`, `sorted()`, `distinct()`
- Terminal operations: `forEach()`, `count()`, `reduce()`
- Collectors API: `toList()`, `groupingBy()`, `joining()`
- Parallel stream processing using `parallelStream()`
- Product filtering and transformation using streams
- Product counting and total price calculation
- Grouping products by category

## Concepts Practised
1. Lambda expressions
2. Functional interfaces
3. Stream API
4. Predicate composition
5. Function composition
6. Method references
7. Strategy pattern using lambdas
8. Intermediate and terminal stream operations
9. Collectors API
10. Parallel streams

## Assessment
- FilterEngine.java: Successfully compiled and executed, including Streams API examples.
- ProductStrategyDemo.java: Verify execution.
- No anonymous inner classes used where a lambda is suitable.

## Git Branch
`day-13-functional-programming`
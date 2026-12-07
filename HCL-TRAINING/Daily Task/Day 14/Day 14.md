\# Day 14 – Streams API



\## Learning Objectives

\- Stream creation

\- Intermediate and terminal operations

\- Collectors API

\- Sequential and parallel streams

\- Stream laziness

\- Functional-style data processing



\## Practical Exercise: Sales Analytics



\*\*File:\*\* `SalesAnalytics.java`



\### Stream Operations Practised

\- filter()

\- map()

\- flatMap()

\- sorted()

\- distinct()

\- limit()

\- reduce()

\- collect()

\- count()

\- anyMatch()



\### Collectors API

\- groupingBy()

\- partitioningBy()

\- toMap()

\- joining()

\- summarizingDouble()

\- summingDouble()



\## Practical Implementation

\- Generated 1,000 sample sales orders.

\- Calculated revenue by category.

\- Identified the top 3 customers by revenue.

\- Partitioned delivered and other orders.

\- Grouped orders by status.

\- Calculated average basket size.

\- Generated a unique, sorted product list.

\- Calculated sales statistics.

\- Used reduce() to calculate total revenue.

\- Demonstrated stream laziness.

\- Compared sequential and parallel processing.



\## Assessment

\- SalesAnalytics.java: Successfully compiled and executed.

\- Total revenue: Rs. 28,75,000.

\- Sequential and parallel calculations produced matching results.

\- All practical examples produced expected results.



\## Key Learning

\- Intermediate operations are lazy.

\- Terminal operations trigger stream execution.

\- Collectors simplify grouping, partitioning and aggregation.

\- Parallel streams can improve CPU-heavy processing, but performance depends on the workload and system.



\## Git Branch

`day-14-streams-api`




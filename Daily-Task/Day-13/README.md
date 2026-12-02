# Day-13: Sales Analytics

## Objective

Analyze 1,000 sample sales orders using Java Stream API and Collectors.

## Reports implemented

| No. | Report | Java Stream operation |
|---|---|---|
| 1 | Revenue by category | groupingBy() + summingDouble() |
| 2 | Top 3 customers | groupingBy() + summingDouble() + sorted() + limit() |
| 3 | Completed and non-completed orders | partitioningBy() |
| 4 | Order count by status | groupingBy() + counting() |
| 5 | Average basket size | averagingInt() |
| 6 | Comma-separated product list | joining() |
| 7 | CPU-heavy sequential vs parallel processing | mapToLong() + summingLong() |

## Important concepts

### 1. groupingBy()

Groups orders based on a property such as category or customer.

### 2. summingDouble()

Calculates total revenue by adding the revenue of each order.

### 3. partitioningBy()

Divides orders into two groups based on a Boolean condition.

### 4. averagingInt()

Calculates the average quantity of products per order.

### 5. joining()

Combines product names into a single comma-separated string.

### 6. Sequential vs Parallel Streams

- Sequential streams process elements one after another.
- Parallel streams divide work across multiple threads.
- Parallel processing is not always faster. Performance depends on workload, hardware, and overhead.

## Stream API best practices

- Avoid modifying external collections inside stream operations.
- Use Collectors for grouping, counting, summing, averaging, and joining.
- Prefer method references when a lambda simply calls an existing method.
- Use parallel streams only when they provide a measurable benefit.

## Conclusion

Implemented sales analytics for 1,000 orders using Java Stream API. Generated category revenue, top customers, status reports, average basket size, and product summaries. Compared sequential and parallel processing for a CPU-intensive operation.
# Day-14: Price Aggregator – Concurrency Essentials

## Objective

Simulate fetching product prices from three suppliers and compare sequential and concurrent execution using Java concurrency features.

## Three execution approaches

### 1. Sequential execution

- Fetches prices one supplier at a time.
- The next supplier starts only after the previous one finishes.
- Takes approximately 4.5 seconds for the simulated delays.

### 2. ExecutorService and Callable

- Uses a fixed thread pool with three threads.
- Callable represents a task that returns a result.
- invokeAll() submits and waits for all tasks.
- Suppliers execute concurrently.

### 3. CompletableFuture and allOf()

- supplyAsync() starts asynchronous tasks.
- allOf() waits for all futures to complete.
- exceptionally() handles a failed supplier.
- A fallback value is returned when Supplier C fails.

## Exception handling

Supplier C is deliberately configured to fail during CompletableFuture execution.

The exceptionally() method handles the failure and returns Rs. 0.0 as a fallback price, allowing the remaining supplier results to be displayed.

## Timing comparison

| Approach | Execution behaviour |
|---|---|
| Sequential | One supplier at a time |
| ExecutorService | Multiple supplier tasks using a thread pool |
| CompletableFuture | Asynchronous supplier tasks |

Actual execution times depend on system performance and thread scheduling.

## Important Java concepts

- Thread
- ExecutorService
- Callable
- Future
- CompletableFuture
- supplyAsync()
- allOf()
- exceptionally()
- shutdown()
- awaitTermination()

## Conclusion

Implemented a simulated price aggregator using sequential execution, ExecutorService with Callable, and CompletableFuture. Compared execution times and handled a supplier failure using exceptionally().
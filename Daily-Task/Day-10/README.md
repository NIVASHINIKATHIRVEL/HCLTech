Experiment 1: Stack frames vs Heap objects
Explanation:
- Stack memory stores method execution details and local variables.
- Heap memory stores objects created using new.
- Each method call creates a stack frame.
- When a method finishes, its stack frame is removed.
- Objects in the heap remain until they become unreachable and are reclaimed.

Experiment 2: Object reachability
Explanation:
- An object is reachable when it can be accessed through a reference from a GC root.
- When no strong reference can reach an object, it becomes eligible for garbage collection.
- Setting a reference to null can make an object eligible for GC if no other strong references exist.
- Garbage collection does not necessarily happen immediately.

Experiment 3: Young and Old Generation
Explanation:

Java commonly uses generational garbage collection.
- Young Generation: Stores newly created objects.
- Old Generation: Stores objects that survive long enough to be promoted.
- Minor GC: Collects garbage from the young generation.
- Major GC: Commonly refers to collection involving the old generation, although terminology and behavior depend on the collector.
- Full GC: Can involve collecting the entire heap.
Note: Modern collectors such as G1 use regions, so GC terminology and behavior vary between JVM collectors.

Experiment 4: Memory pitfalls
Explanation:

There are two examples in this experiment.
1. Growing static collections: Static collections can retain objects throughout the lifetime of the class loader. If we continuously add objects without removing them, memory usage increases.
2. Unclosed resources: Files and database connections should be closed after use. Try-with-resources automatically closes supported resources and prevents resource leaks.

Experiment 5: String concatenation and Integer cache
Explanation:
- Strings are immutable in Java.
- Repeated string concatenation inside loops can create many intermediate String objects.
- StringBuilder is more efficient for repeated modifications.
- Java caches commonly used Integer objects from -128 to 127.
- == compares object references, whereas equals() compares values.

Output:
EXPERIMENT 1: STACK VS HEAP
Local variable age: 22
Employee ID: 101
Employee name: Priya

EXPERIMENT 2: OBJECT REACHABILITY
Before removing reference: true
Strong reference removed.
Requesting garbage collection...
Object still available: false
Note: GC execution is not guaranteed.

EXPERIMENT 3: GENERATIONAL GC
Created 100 temporary objects.
Temporary object references cleared.
Garbage collection requested.
Actual GC activity depends on JVM.

EXPERIMENT 4: MEMORY PITFALLS
Static collection size: 5
Static collection size after clear: 0
Resource opened.
Resource closed before try-with-resources: false
Resource opened.
Using resource safely.
Resource closed.
Try-with-resources closed automatically.

EXPERIMENT 5: STRING AND INTEGER
String concatenation result: 01234
StringBuilder result: 01234
127 using == : true
128 using == : false
128 using equals(): true

All five experiments completed.
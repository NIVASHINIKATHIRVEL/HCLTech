import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
public class MemoryManagementDemo {
    // Used in Experiment 4: Static collection
    static List<byte[]> staticData = new ArrayList<>();
    // Experiment 1: Stack and Heap
    static class Employee {
        int id;
        String name;
        Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }
    static void stackHeapExperiment() {
        System.out.println("\nEXPERIMENT 1: STACK VS HEAP");
        int age = 22;
        Employee emp = new Employee(101, "Priya");
        System.out.println("Local variable age: " + age);
        System.out.println("Employee ID: " + emp.id);
        System.out.println("Employee name: " + emp.name);
    }
    // Experiment 2: Object Reachability
    static void reachabilityExperiment() {
        System.out.println("\nEXPERIMENT 2: OBJECT REACHABILITY");
        Employee emp = new Employee(102, "Arun");
        WeakReference<Employee> weakRef =
                new WeakReference<>(emp);
        System.out.println("Before removing reference: "
                + (weakRef.get() != null));
        emp = null;
        System.out.println("Strong reference removed.");
        System.out.println("Requesting garbage collection...");
        System.gc();
        System.out.println("Object still available: "
                + (weakRef.get() != null));
        System.out.println("Note: GC execution is not guaranteed.");
    }

    // Experiment 3: Generational Garbage Collection
    static void generationalGCExperiment() {
        System.out.println("\nEXPERIMENT 3: GENERATIONAL GC");
        List<byte[]> temporaryObjects = new ArrayList<>();
        // Create short-lived objects
        for (int i = 0; i < 100; i++) {
            temporaryObjects.add(new byte[1024]);
        }
        System.out.println("Created 100 temporary objects.");
        temporaryObjects.clear();
        System.out.println("Temporary object references cleared.");
        System.gc();
        System.out.println("Garbage collection requested.");
        System.out.println("Actual GC activity depends on JVM.");
    }
    // Experiment 4: Memory Pitfalls

    // Custom resource to demonstrate closing
    static class DemoResource implements AutoCloseable {
        private boolean closed = false;
        DemoResource() {
            System.out.println("Resource opened.");
        }
        @Override
        public void close() {
            closed = true;
            System.out.println("Resource closed.");
        }
        public boolean isClosed() {
            return closed;
        }
    }

    static void memoryPitfallsExperiment() {
        System.out.println("\nEXPERIMENT 4: MEMORY PITFALLS");

        // Pitfall 1: Growing static collection
        for (int i = 0; i < 5; i++) {
            staticData.add(new byte[1024]);
        }
        System.out.println("Static collection size: "
                + staticData.size());
        staticData.clear();
        System.out.println("Static collection size after clear: "
                + staticData.size());

        // Pitfall 2: Unclosed resource
        DemoResource resource = new DemoResource();

        System.out.println("Resource closed before try-with-resources: "
                + resource.isClosed());
        try (DemoResource safeResource = new DemoResource()) {
            System.out.println("Using resource safely.");
        }
        System.out.println("Try-with-resources closed automatically.");
    }

    // Experiment 5: String and Integer Pitfalls
    static void stringIntegerExperiment() {

        System.out.println("\nEXPERIMENT 5: STRING AND INTEGER");
        String result = "";
        for (int i = 0; i < 5; i++) {
            result = result + i;
        }
        System.out.println("String concatenation result: " + result);
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            builder.append(i);
        }
        System.out.println("StringBuilder result: " + builder);
        Integer a = Integer.valueOf(127);
        Integer b = Integer.valueOf(127);
        Integer x = Integer.valueOf(128);
        Integer y = Integer.valueOf(128);
        System.out.println("127 using == : " + (a == b));
        System.out.println("128 using == : " + (x == y));
        System.out.println("128 using equals(): " + x.equals(y));
    }
    public static void main(String[] args) {
        stackHeapExperiment();
        reachabilityExperiment();
        generationalGCExperiment();
        memoryPitfallsExperiment();
        stringIntegerExperiment();
        System.out.println("\nAll five experiments completed.");
    }
}

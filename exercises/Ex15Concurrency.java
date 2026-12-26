import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

/*
 * Exercise 15: Functional interfaces and concurrency
 *
 * DO THIS IN SHORT SESSIONS between timed problems, after Ex14.
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Write your tests in main (hints are there), then run:  java -ea exercises/Ex15Concurrency.java
 *
 * Topics: Predicate, Consumer, Supplier, BiFunction, race conditions, synchronized,
 *         AtomicInteger, ConcurrentHashMap, ExecutorService, Future
 *
 *   Interface            Takes        Returns     Method you call
 *   Function<T, R>       one          one         f.apply(x)
 *   Predicate<T>         one          boolean     p.test(x)
 *   Consumer<T>          one          nothing     c.accept(x)
 *   Supplier<T>          nothing      one         s.get()
 *   BiFunction<A, B, R>  two          one         f.apply(a, b)      ("Bi" just means two inputs)
 *
 *   Coming from Go           Java
 *   go func() { ... }()      pool.submit(() -> { ... })
 *   sync.Mutex               synchronized
 *   atomic.AddInt64          AtomicInteger.incrementAndGet()
 *   WaitGroup.Wait()         pool.invokeAll(tasks), or future.get()
 */
public class Ex15Concurrency {

    // ---------- Part 1: functional interfaces ----------

    /** A new list with only the items that pass the test: ([1, 2, 3, 4], n -> n > 2) -> [3, 4]. Use a loop. */
    static <T> List<T> keepIf(List<T> items, Predicate<T> test) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Hand every item to the action, in order. Nothing to return: a Consumer only DOES something. */
    static <T> void doForEach(List<T> items, Consumer<T> action) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Return value if it isn't null, otherwise ask the supplier. Don't call the supplier when you don't need it. */
    static <T> T orElseGet(T value, Supplier<T> fallback) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Combine two lists of the same length, item by item: ([1, 2], [10, 20], (x, y) -> x + y) -> [11, 22] */
    static <A, B, R> List<R> combine(List<A> as, List<B> bs, BiFunction<A, B, R> f) {
        throw new UnsupportedOperationException("TODO");
    }

    // ---------- Part 2: concurrency ----------

    /**
     * BROKEN on purpose, already written. count++ is really three steps: read, add, write.
     * Two threads can read the same value, so one of the adds gets lost. That's a race condition.
     */
    static class UnsafeCounter {
        private int count = 0;

        void increment() { count++; }

        int get() { return count; }
    }

    /** Fix it with `synchronized`, so only one thread at a time gets in. Does get() need it too? Why? */
    static class LockedCounter {
        private int count = 0;

        void increment() {
            throw new UnsupportedOperationException("TODO");
        }

        int get() {
            throw new UnsupportedOperationException("TODO");
        }
    }

    /** Fix it again with no lock, using the AtomicInteger. */
    static class AtomicCounter {
        private final AtomicInteger count = new AtomicInteger();

        void increment() {
            throw new UnsupportedOperationException("TODO");
        }

        int get() {
            throw new UnsupportedOperationException("TODO");
        }
    }

    /**
     * Test helper, already done: 8 threads each run the action 10,000 times (80,000 in total), then it waits for them all.
     * If an action throws, future.get() throws too, so a TODO can't hide in a background thread.
     */
    static void hammer(Runnable action) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(8);
        try {
            List<Future<?>> futures = new ArrayList<>();
            for (int t = 0; t < 8; t++) {
                futures.add(pool.submit(() -> {
                    for (int i = 0; i < 10_000; i++) action.run();
                }));
            }
            for (Future<?> f : futures) f.get();
        } finally {
            pool.shutdown();
            pool.awaitTermination(5, TimeUnit.SECONDS);
        }
    }

    /**
     * Add one play for this song. Many threads may call this on the same map at once.
     * Hint: map.merge(key, 1, Integer::sum) is ONE safe step on a ConcurrentHashMap.
     * Why is map.put(song, map.get(song) + 1) still broken, even on a ConcurrentHashMap?
     */
    static void recordPlay(ConcurrentHashMap<String, Integer> plays, String song) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Run every task on a pool of 4 threads and add up the results.
     * Hint: List<Future<Integer>> futures = pool.invokeAll(tasks);  then future.get() on each one.
     * Always shut the pool down, even if a task fails: put pool.shutdown() in a finally block.
     */
    static int sumAll(List<Callable<Integer>> tasks) throws Exception {
        throw new UnsupportedOperationException("TODO");
    }

    public static void main(String[] args) throws Exception {
        // Asserts are OFF unless you run with -ea. This stops you thinking tests passed when none ran.
        boolean on = false;
        assert on = true;
        if (!on) throw new IllegalStateException("Asserts are off. Run: java -ea exercises/Ex15Concurrency.java");

        // See the race for yourself. This should say 80000. Run it a few times: it usually comes up short.
        UnsafeCounter unsafe = new UnsafeCounter();
        hammer(() -> unsafe.increment());
        System.out.println("UnsafeCounter: wanted 80000, got " + unsafe.get());

        // Work out the expected answer yourself from the method's comment, not by running your code.
        // Each "DATA" line shows normal input -> output, and how many tests you owe that method.

        // DATA keepIf [2 tests]: (List.of(1, 2, 3, 4), n -> n > 2) -> List.of(3, 4)
        // TEST keepIf: a normal case, and a test that nothing passes.

        // DATA doForEach [1 test]: make an empty ArrayList<String> called seen, then doForEach(List.of("a", "b"), s -> seen.add(s))
        // TEST doForEach: it returns nothing, so what can you assert on? (You did this with removeValue.)

        // DATA orElseGet [3 tests]: ("hi", () -> "backup") -> "hi"
        // TEST orElseGet: a value that is there, and a null.
        // TEST orElseGet: prove the supplier is NOT called when it isn't needed. A supplier that throws is one way.

        // DATA combine [2 tests]: (List.of(1, 2), List.of(10, 20), (x, y) -> x + y) -> List.of(11, 22)
        // TEST combine: numbers, and then two lists of different types, like names and ages into text.

        // DATA LockedCounter [1 test]: hammer(() -> counter.increment()), then get() -> 80000
        // TEST LockedCounter: run the whole file five times. Does it pass every time?

        // DATA AtomicCounter [1 test]: the same test -> 80000
        // TEST AtomicCounter: when would you still need synchronized instead? Think about changing TWO values together.

        // DATA recordPlay [2 tests]: play "Halo" twice, then plays.get("Halo") -> 2
        // TEST recordPlay: two plays of one song and one of another. Compare with Map.of(...).
        // TEST recordPlay: hammer it with one song. What should the total be?

        // DATA sumAll [2 tests]: List.of(() -> 1, () -> 2, () -> 3) -> 6
        // TEST sumAll: a few tasks, and an empty list.

        // SAY IT OUT LOUD, in under a minute each, the way you'd tell an interviewer:
        //   1. What is a race condition? Use UnsafeCounter as your example.
        //   2. synchronized, AtomicInteger or ConcurrentHashMap: when would you use each?
        //   3. What is a deadlock, and how does always taking locks in the same order prevent it?
        //   4. Why use a thread pool instead of starting a new thread for every request?

        System.out.println("Ex15Concurrency: no assert failed.");
    }
}

import java.util.Arrays;
import java.util.Objects;

/**
 * Tiny test helper used by every exercise. You don't need to edit this file,
 * but reading it is good practice once you reach the generics exercise.
 */
public final class Check {
    private static int passed = 0;
    private static int failed = 0;
    private static int todo = 0;

    private Check() {}

    /** Like java.util.function.Supplier, but allowed to throw checked exceptions. */
    @FunctionalInterface
    public interface ThrowingSupplier<T> {
        T get() throws Exception;
    }

    /** Like Runnable, but allowed to throw checked exceptions. */
    @FunctionalInterface
    public interface ThrowingRunnable {
        void run() throws Exception;
    }

    /** Passes when {@code actual} returns a value equal to {@code expected}. */
    public static void eq(String name, Object expected, ThrowingSupplier<?> actual) {
        try {
            Object got = actual.get();
            if (Objects.deepEquals(expected, got)) {
                pass(name);
            } else {
                fail(name, "expected " + show(expected) + " but got " + show(got));
            }
        } catch (Throwable t) {
            if (isTodo(t)) todo(name);
            else fail(name, "threw " + t);
        }
    }

    /** Passes when two doubles are within 0.001 of each other. */
    public static void close(String name, double expected, ThrowingSupplier<Double> actual) {
        try {
            double got = actual.get();
            if (Math.abs(expected - got) < 1e-3) {
                pass(name);
            } else {
                fail(name, "expected " + expected + " but got " + got);
            }
        } catch (Throwable t) {
            if (isTodo(t)) todo(name);
            else fail(name, "threw " + t);
        }
    }

    /** Passes when running {@code code} throws an exception of the given type. */
    public static void throwsEx(String name, Class<? extends Throwable> type, ThrowingRunnable code) {
        try {
            code.run();
            fail(name, "expected " + type.getSimpleName() + " to be thrown, but nothing was thrown");
        } catch (Throwable t) {
            if (isTodo(t)) todo(name);
            else if (type.isInstance(t)) pass(name);
            else fail(name, "expected " + type.getSimpleName() + " but got " + t);
        }
    }

    /** Prints the summary. Exits with status 0 only if every check passed. */
    public static void done() {
        int total = passed + failed + todo;
        System.out.println();
        if (total == 0) {
            System.out.println("No tests written yet. Add some in main.");
            System.exit(1);
        }
        if (failed == 0 && todo == 0) {
            System.out.println("All " + total + " checks passed. Nice work!");
            System.exit(0);
        }
        System.out.printf("%d/%d passed, %d failing, %d not started%n", passed, total, failed, todo);
        System.exit(1);
    }

    private static boolean isTodo(Throwable t) {
        return t instanceof UnsupportedOperationException && "TODO".equals(t.getMessage());
    }

    private static void pass(String name) {
        passed++;
        System.out.println("  PASS  " + name);
    }

    private static void fail(String name, String why) {
        failed++;
        System.out.println("  FAIL  " + name);
        System.out.println("        " + why);
    }

    private static void todo(String name) {
        todo++;
        System.out.println("  TODO  " + name);
    }

    private static String show(Object o) {
        if (o == null) return "null";
        if (o instanceof String s) return "\"" + s.replace("\n", "\\n") + "\"";
        if (o instanceof Character c) return "'" + c + "'";
        if (o.getClass().isArray()) {
            String s = Arrays.deepToString(new Object[] {o});
            return s.substring(1, s.length() - 1);
        }
        return o.toString();
    }
}

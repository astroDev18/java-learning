import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/*
 * Exercise 10: Exceptions and files
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Write your tests in main (hints are there), then run:  java -ea exercises/Ex10Exceptions.java
 *
 * Topics: try/catch, throw, checked vs unchecked exceptions, custom exceptions,
 *         try-with-resources
 */
public class Ex10Exceptions {

    /** A custom CHECKED exception (it extends Exception, not RuntimeException). Already written. */
    static class InsufficientFundsException extends Exception {
        InsufficientFundsException(String message) {
            super(message);
        }
    }

    /**
     * Parse an age from text (allow spaces around it).
     * Throw IllegalArgumentException if it isn't a number, or isn't between 0 and 150.
     * Hint: Integer.parseInt throws NumberFormatException. Catch it and throw your own exception.
     */
    static int parseAge(String text) {
        throw new UnsupportedOperationException("TODO");
    }

    /** a / b, but return `fallback` instead of crashing when b is 0. Use try/catch with ArithmeticException. */
    static int divideOr(int a, int b, int fallback) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Return the new balance, or throw InsufficientFundsException if amount > balance. Note the `throws` clause. */
    static double withdraw(double balance, double amount) throws InsufficientFundsException {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * The first line of a file, or "" if the file is empty or can't be read.
     * Use try-with-resources so the file is always closed:
     *   try (BufferedReader reader = Files.newBufferedReader(file)) { ... }
     */
    static String firstLine(Path file) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Run every task and count how many threw a RuntimeException. Keep going after a failure. */
    static int countFailures(List<Runnable> tasks) {
        throw new UnsupportedOperationException("TODO");
    }

    public static void main(String[] args) throws Exception {
        // Asserts are OFF unless you run with -ea. This stops you thinking tests passed when none ran.
        boolean on = false;
        assert on = true;
        if (!on) throw new IllegalStateException("Asserts are off. Run: java -ea exercises/Ex10Exceptions.java");

        // Write your own tests here with Java's built-in assert:
        //   assert add(2, 3) == 5 : "2 + 3";                       int, long, char, boolean
        //   assert name(1).equals("Ann") : name(1);                text, lists, maps, objects (not ==)
        //   assert Math.abs(half(3) - 1.5) < 0.001 : half(3);      doubles
        //   assert Arrays.equals(new int[] {1, 2}, firstTwo(a));   arrays (deepEquals for 2D)
        //   try { parse("x"); assert false : "should have thrown"; }
        //   catch (IllegalArgumentException e) { }                 exceptions
        // Work out the expected answer yourself from the method's comment, not by running your code.
        // Delete each "TEST" hint once you've covered it.
        // Each "DATA" line shows normal input -> output, and how many tests you owe that method.
        // Put the tests under it. The sample is only the easy case. The edge cases are yours to find.

        // Files to use in the firstLine tests (they're deleted again at the end)
        Path file = Files.createTempFile("ex10", ".txt");
        Files.writeString(file, "first\nsecond\n");
        Path empty = Files.createTempFile("ex10-empty", ".txt");

        // DATA parseAge [4 tests]: "42" -> 42
        // TEST parseAge: a valid age with spaces around it.
        // TEST parseAge: text that isn't a number. NumberFormatException IS an IllegalArgumentException, so does catching that prove you threw your own? Look at the message or getClass().
        // TEST parseAge: both ends of the allowed range, and one step outside each.

        // DATA divideOr [2 tests]: (10, 2, -1) -> 5
        // TEST divideOr: a normal division, and a division by zero.

        // DATA withdraw [3 tests]: (100.0, 30.0) -> 70.0
        // TEST withdraw: enough money, exactly enough, and not enough (should throw InsufficientFundsException).

        // DATA firstLine [3 tests]: file -> "first"
        // TEST firstLine: `file`, `empty`, and a path that doesn't exist (Path.of("...")).

        // DATA countFailures [2 tests]: List.<Runnable>of(() -> {}) -> 0
        // TEST countFailures: a List<Runnable> mixing good and bad tasks: () -> { throw new IllegalStateException("boom"); }
        // TEST countFailures: put a good task after a bad one. What does that prove?

        Files.deleteIfExists(file);
        Files.deleteIfExists(empty);
        System.out.println("Ex10Exceptions: no assert failed.");
    }
}

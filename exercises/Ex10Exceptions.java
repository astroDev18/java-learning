import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/*
 * Exercise 10: Exceptions and files
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Run the checks with  ./check 10  (or F5 in Neovim) until everything passes.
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

    public static void main(String[] args) throws IOException {
        Check.eq("parseAge(\" 42 \")", 42, () -> parseAge(" 42 "));
        Check.throwsEx("parseAge(\"abc\") throws", IllegalArgumentException.class, () -> parseAge("abc"));
        Check.throwsEx("parseAge(\"200\") throws", IllegalArgumentException.class, () -> parseAge("200"));
        Check.throwsEx("parseAge(\"-1\") throws", IllegalArgumentException.class, () -> parseAge("-1"));
        Check.eq("divideOr(10, 2, -1)", 5, () -> divideOr(10, 2, -1));
        Check.eq("divideOr(1, 0, -1)", -1, () -> divideOr(1, 0, -1));
        Check.eq("withdraw(100, 30)", 70.0, () -> withdraw(100, 30));
        Check.throwsEx("withdraw(10, 20) throws", InsufficientFundsException.class, () -> withdraw(10, 20));

        Path file = Files.createTempFile("ex10", ".txt");
        Files.writeString(file, "first\nsecond\n");
        Path empty = Files.createTempFile("ex10-empty", ".txt");
        Check.eq("firstLine(file)", "first", () -> firstLine(file));
        Check.eq("firstLine(empty file)", "", () -> firstLine(empty));
        Check.eq("firstLine(missing file)", "", () -> firstLine(Path.of("no-such-file.txt")));
        Files.deleteIfExists(file);
        Files.deleteIfExists(empty);

        List<Runnable> tasks = List.of(
                () -> { },
                () -> { throw new IllegalStateException("boom"); },
                () -> Integer.parseInt("not a number"),
                () -> System.out.print(""));
        Check.eq("countFailures(4 tasks, 2 fail)", 2, () -> countFailures(tasks));
        Check.done();
    }
}

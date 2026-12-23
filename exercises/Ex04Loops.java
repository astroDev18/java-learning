/*
 * Exercise 04: Loops
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Run the checks with  ./check 04  (or F5 in Neovim) until everything passes.
 *
 * Topics: for, while, nested loops, accumulators, long vs int
 */
public class Ex04Loops {

    /** 1 + 2 + ... + n (and sumTo(0) is 0). Use a loop, not the formula. */
    static int sumTo(int n) {
        throw new UnsupportedOperationException("TODO");
    }

    /** n! = 1 * 2 * ... * n, and 0! is 1. Returns a long because factorials get big fast. */
    static long factorial(int n) {
        throw new UnsupportedOperationException("TODO");
    }

    /** True if n is prime. Numbers below 2 are not prime. Hint: only check divisors up to the square root. */
    static boolean isPrime(int n) {
        throw new UnsupportedOperationException("TODO");
    }

    /** How many digits: 0 -> 1, 12345 -> 5, -42 -> 2 */
    static int countDigits(int n) {
        throw new UnsupportedOperationException("TODO");
    }

    /** The first `count` multiples of n separated by spaces: (3, 4) -> "3 6 9 12" */
    static String multiples(int n, int count) {
        throw new UnsupportedOperationException("TODO");
    }

    /** A triangle of stars, rows separated by "\n" (no newline at the end): 3 -> "*\n**\n***". Use nested loops. */
    static String triangle(int height) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Collatz: if n is even, halve it, otherwise make it 3n + 1. How many steps until n is 1? 6 -> 8 */
    static int collatzSteps(int n) {
        throw new UnsupportedOperationException("TODO");
    }

    public static void main(String[] args) {
        Check.eq("sumTo(10)", 55, () -> sumTo(10));
        Check.eq("sumTo(0)", 0, () -> sumTo(0));
        Check.eq("factorial(0)", 1L, () -> factorial(0));
        Check.eq("factorial(5)", 120L, () -> factorial(5));
        Check.eq("factorial(20)", 2432902008176640000L, () -> factorial(20));
        Check.eq("isPrime(2)", true, () -> isPrime(2));
        Check.eq("isPrime(17)", true, () -> isPrime(17));
        Check.eq("isPrime(1)", false, () -> isPrime(1));
        Check.eq("isPrime(21)", false, () -> isPrime(21));
        Check.eq("isPrime(7919)", true, () -> isPrime(7919));
        Check.eq("countDigits(0)", 1, () -> countDigits(0));
        Check.eq("countDigits(12345)", 5, () -> countDigits(12345));
        Check.eq("countDigits(-42)", 2, () -> countDigits(-42));
        Check.eq("multiples(3, 4)", "3 6 9 12", () -> multiples(3, 4));
        Check.eq("multiples(5, 1)", "5", () -> multiples(5, 1));
        Check.eq("triangle(3)", "*\n**\n***", () -> triangle(3));
        Check.eq("triangle(1)", "*", () -> triangle(1));
        Check.eq("collatzSteps(6)", 8, () -> collatzSteps(6));
        Check.eq("collatzSteps(1)", 0, () -> collatzSteps(1));
        Check.done();
    }
}

/*
 * Exercise 06: Methods and recursion
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Run the checks with  ./check 06  (or F5 in Neovim) until everything passes.
 *
 * Topics: base cases, recursive cases, helper methods. No loops in this exercise!
 */
public class Ex06Recursion {

    /** fib(0) = 0, fib(1) = 1, fib(n) = fib(n - 1) + fib(n - 2) */
    static int fib(int n) {
        throw new UnsupportedOperationException("TODO");
    }

    /** base to the power exp (exp >= 0) without Math.pow. Bonus: make it fast by computing power(base, exp / 2) once. */
    static long power(long base, int exp) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Sum of the digits of a non-negative number: 1234 -> 10. Hint: n % 10 and n / 10. */
    static int sumDigits(int n) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Palindrome check: compare the first and last characters, then recurse on the middle. */
    static boolean isPalindrome(String s) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Binary search: index of target in a sorted array, or -1. This one is done; write the helper below. */
    static int binarySearch(int[] sorted, int target) {
        return search(sorted, target, 0, sorted.length - 1);
    }

    /** Look for target between indexes lo and hi (inclusive). Check the middle, then recurse on one half. */
    static int search(int[] sorted, int target, int lo, int hi) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Fewest moves to solve the Towers of Hanoi with n disks: moves(1) = 1, moves(n) = 2 * moves(n - 1) + 1 */
    static long hanoiMoves(int n) {
        throw new UnsupportedOperationException("TODO");
    }

    public static void main(String[] args) {
        Check.eq("fib(0)", 0, () -> fib(0));
        Check.eq("fib(1)", 1, () -> fib(1));
        Check.eq("fib(10)", 55, () -> fib(10));
        Check.eq("fib(20)", 6765, () -> fib(20));
        Check.eq("power(2, 10)", 1024L, () -> power(2, 10));
        Check.eq("power(3, 0)", 1L, () -> power(3, 0));
        Check.eq("power(2, 62)", 4611686018427387904L, () -> power(2, 62));
        Check.eq("sumDigits(1234)", 10, () -> sumDigits(1234));
        Check.eq("sumDigits(7)", 7, () -> sumDigits(7));
        Check.eq("isPalindrome(\"racecar\")", true, () -> isPalindrome("racecar"));
        Check.eq("isPalindrome(\"abca\")", false, () -> isPalindrome("abca"));
        Check.eq("isPalindrome(\"\")", true, () -> isPalindrome(""));
        int[] sorted = {1, 3, 5, 7, 9, 11};
        Check.eq("binarySearch(..., 7)", 3, () -> binarySearch(sorted, 7));
        Check.eq("binarySearch(..., 1)", 0, () -> binarySearch(sorted, 1));
        Check.eq("binarySearch(..., 11)", 5, () -> binarySearch(sorted, 11));
        Check.eq("binarySearch(..., 4)", -1, () -> binarySearch(sorted, 4));
        Check.eq("hanoiMoves(1)", 1L, () -> hanoiMoves(1));
        Check.eq("hanoiMoves(3)", 7L, () -> hanoiMoves(3));
        Check.eq("hanoiMoves(10)", 1023L, () -> hanoiMoves(10));
        Check.done();
    }
}

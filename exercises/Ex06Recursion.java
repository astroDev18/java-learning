/*
 * Exercise 06: Methods and recursion
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Write your tests in main (hints are there), then run:  java -ea exercises/Ex06Recursion.java
 *
 * Topics: base cases, recursive cases, helper methods. No loops in this exercise!
 */

import java.util.HashMap;
public class Ex06Recursion {

    /** fib(0) = 0, fib(1) = 1, fib(n) = fib(n - 1) + fib(n - 2) */
    static HashMap<Integer,Integer> memo = new HashMap<>();
    static int fib(int n) {
        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }
        if (memo.containsKey(n)) {
            return memo.get(n);
        } 
        int sum = fib(n-1) + fib(n-2);
        memo.put(n, sum);

        return sum;
    }

    /** base to the power exp (exp >= 0) without Math.pow. Bonus: make it fast by computing power(base, exp / 2) once. */
    static long power(long base, int exp) {
        if (exp == 0) {
            return 1;
        }
        
        long half = power(base, exp/2);
        
        if (exp % 2 == 0) {
            return half*half;
        } else {
            return base * half * half;
        }
    }

    /** Sum of the digits of a non-negative number: 1234 -> 10. Hint: n % 10 and n / 10. */
    static int sumDigits(int n) {
        if (n == 0) {
            return 0;
        }
        return n % 10 + sumDigits(n/10);
    }

    /** Palindrome check: compare the first and last characters, then recurse on the middle. */
    static boolean isPalindrome(String s) {
        if (s.length() <= 1) {
            return true;
        }
        char first = s.charAt(0);
        char last = s.charAt(s.length()-1);

        if (first != last) {
            return false;
        }
        
        return isPalindrome(s.substring(1, s.length()-1));
    }

    /** Binary search: index of target in a sorted array, or -1. This one is done; write the helper below. */
    static int binarySearch(int[] sorted, int target) {
        return search(sorted, target, 0, sorted.length-1);
    }


    /** Look for target between indexes lo and hi (inclusive). Check the middle, then recurse on one half. */
    static int search(int[] sorted, int target, int lo, int hi) {

        if (lo > hi) {
            return -1;
        }

        int mid = (lo + hi) / 2;
        
        if (sorted[mid] == target) {
            return mid;
        }

        
        if (target < sorted[mid]) {
            return search(sorted, target, lo, mid-1);
        } else {
            return search(sorted, target, mid+1, hi);
        }
    }

    /** Fewest moves to solve the Towers of Hanoi with n disks: moves(1) = 1, moves(n) = 2 * moves(n - 1) + 1 */
    static long hanoiMoves(int n) {
        
        if (n == 1) {
            return 1;
        }

        return 2*hanoiMoves(n-1) + 1;
    }

    public static void main(String[] args) {
        // Asserts are OFF unless you run with -ea. This stops you thinking tests passed when none ran.
        boolean on = false;
        assert on = true;
        if (!on) throw new IllegalStateException("Asserts are off. Run: java -ea exercises/Ex06Recursion.java");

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

        // DATA fib [3 tests]: 7 -> 13
        // TEST fib: every base case.
        // TEST fib: one larger value that you can check by hand.
        int fib = fib(7);
        assert fib == 13 : "Expected 13, got " + fib;

        int fib2 = fib(0);
        assert fib2 == 0 : "Expected 0, got " + fib;

        int fib3 = fib(1);
        assert fib3 == 1 : "Expected 1, got " + fib;
        
        System.out.println(fib(40));
        // DATA power [4 tests]: (2L, 5) -> 32L
        // TEST power: an ordinary case. The result is a long, so write big values with an L.
        // TEST power: the base case, exp = 0.
        // TEST power: an odd and an even exponent (they take different paths if you do the bonus), and one too big for an int.
        long test_power = power(2L, 5);
        assert test_power == 32L : "Expected 32L, got " + test_power;

        long test_power2 = power(10, 0);
        assert test_power2 == 1L : "Expected 1L, got " + test_power2;
        
        long test_power3 = power(5L, 3);
        assert test_power3 == 125L : "Expected 125L, got " + test_power3;

        long test_power4 = power(5L, 4);
        assert test_power4 == 625L : "Expected 625L, got " + test_power4;

        long test_power5 = power(2L, 40);
        assert test_power5 == 1099511627776L : "Expected 1,099,511,627,776, got " + test_power5;


        // DATA sumDigits [2 tests]: 1234 -> 10
        // TEST sumDigits: several digits, and a single digit.
        int test_sumDigit = sumDigits(1234);
        assert test_sumDigit == 10 : "Expected 10, got " + test_sumDigit;

        
        int test_sumDigit2 = sumDigits(2);
        assert test_sumDigit2 == 2 : "Expected 2, got " + test_sumDigit;
        
        // DATA isPalindrome [4 tests]: "level" -> true
        // TEST isPalindrome: a yes and a no. Find a "no" whose first and last letters DO match.
        // TEST isPalindrome: the empty string and an even-length palindrome. Which base case does each one reach?

        boolean test_isPalindrome = isPalindrome("level");
        assert test_isPalindrome == true : "Expected True, got " + test_isPalindrome;

        
        boolean test_isPalindrome2 = isPalindrome("levl");
        assert test_isPalindrome2 == false : "Expected false, got " + test_isPalindrome;
       
        
        boolean test_isPalindrome3 = isPalindrome("aba");
        assert test_isPalindrome3 == true : "Expected true, got " + test_isPalindrome;


        boolean test_isPalindrome4 = isPalindrome("");
        assert test_isPalindrome4 == true : "Expected true, got " + test_isPalindrome;
        // DATA binarySearch [4 tests]: (new int[] {1, 3, 5, 7, 9}, 7) -> 3
        // DATA binarySearch [4 tests]: (new int[] {1, 3, 5, 7, 9}, 7) -> 3
        // DATA binarySearch [4 tests]: (new int[] {1, 3, 5, 7, 9}, 7) -> 3
        // TEST binarySearch: a target in the middle, and at the very first and very last index.
        // TEST binarySearch: a missing target. If your base case is wrong this one never returns, or overflows the stack.
        int[] binary = {1,3,4,7,9};
        int test_binarySearch = binarySearch(binary, 7);
        assert test_binarySearch == 3 : "Expected 7, got " + test_binarySearch; 
        
        int[] binary2 = {1,3,4,7,9};
        int test_binarySearch2 = binarySearch(binary2, 1);
        assert test_binarySearch2 == 0 : "Expected 1, got " + test_binarySearch2; 
        
        int[] binary3 = {1,3,4,7,9};
        int test_binarySearch3 = binarySearch(binary3, 9);
        assert test_binarySearch3 == 4 : "Expected 9, got " + test_binarySearch3; 
        
        
        int[] binary4 = {1,3,4,7,9};
        int test_binarySearch4 = binarySearch(binary4, 8);
        assert test_binarySearch4 == -1 : "Expected -1, got " + test_binarySearch3; 

        // DATA hanoiMoves [2 tests]: 3 -> 7L
        // TEST hanoiMoves: the base case, and a couple of larger values from the formula.
        long test_hanoi = hanoiMoves(3);
        assert test_hanoi == 7 : "Expected 7L got, " + test_hanoi;

        long test_hanoi2 = hanoiMoves(1);
        assert test_hanoi2 == 1 : "Expected 1L got, " + test_hanoi2;
        System.out.println("Ex06Recursion: no assert failed.");
    }
}

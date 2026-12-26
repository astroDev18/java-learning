/*
 * Exercise 04: Loops
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Write your tests in main (hints are there), then run:  java -ea exercises/Ex04Loops.java
 *
 * Topics: for, while, nested loops, accumulators, long vs int
 *
 */
/*
public class Ex09Test {
    public static void main(String[] args) {
        var thing = Ex04Loops(5);
        
        int test1 = thing.sumTo(4);
        assert test1 == 10 : "Expected 10"
    }
}
*/

public class Ex04Loops {
/*
    int number = 0;
    public Ex04Loops (int number) {
        this.number = number;
        this.sumTo(10);
    }
    */
    /** 1 + 2 + ... + n (and sumTo(0) is 0). Use a loop, not the formula. */
    private static int sumTo(int n) {
        int total = 0;
        for (int i = 0; i<=n; i++) {
            total += i;
        }
        return total;
    };
    

    /** n! = 1 * 2 * ... * n, and 0! is 1. Returns a long because factorials get big fast. */
    static long factorial(int n) {
        long result=1;


        for (int i = 1; i<=n; i++) {
            result *= i;
        }
        return result;
    }

    /** True if n is prime. Numbers below 2 are not prime. Hint: only check divisors up to the square root. */

    static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i*i <= n; i++) {
            if (n % i == 0) {
                
                return false;
            }
        }
        return true;
    }

    /** How many digits: 0 -> 1, 12345 -> 5, -42 -> 2 */
    static int countDigits(int n) {
        n = Math.abs(n);
        if (n == 0) {
            return 1;
        }
        int count = 0;
       while (n > 0) {
           n = n / 10;
           count++;
       }
       return count;
    }

    /** The first `count` multiples of n separated by spaces: (3, 4) -> "3 6 9 12" */
    static String multiples(int n, int count) {
        StringBuilder result = new StringBuilder();
        int temp = n;
        for (int i = 1; i <= count; i++) {
            if (i != 1) {
                result.append(" ");
            }
            result.append(temp * i);
        }
        return result.toString();
    }

    /** A triangle of stars, rows separated by "\n" (no newline at the end): 3 -> "*\n**\n***". Use nested loops. */
    static String triangle(int height) {
        StringBuilder tri = new StringBuilder();

        for (int i = 1; i <= height; i++) {
            if (i != 1) {
                tri.append("\n");
            }

            tri.append("*".repeat(i));
        }
        return tri.toString();
    }

    /** Collatz: if n is even, halve it, otherwise make it 3n + 1. How many steps until n is 1? 6 -> 8 */
    static int collatzSteps(int n) {
        int count = 0;
        while (n != 1) {
            if (n % 2 == 0) {
                n = n / 2;
                count++;
            } else {
                n = 3*n + 1;
                count++;
            }
            
        }
        return count;
    }

    public static void main(String[] args) {
        // Asserts are OFF unless you run with -ea. This stops you thinking tests passed when none ran.
        boolean on = false;
        assert on = true;
        if (!on) throw new IllegalStateException("Asserts are off. Run: java -ea exercises/Ex04Loops.java");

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

        // DATA sumTo [2 tests]: 4 -> 10
        // TEST sumTo: a small n you can add up by hand.
        // TEST sumTo: the case where the loop shouldn't run at all.
        int test1 = sumTo(4);
        assert test1 == 10 : "Expected 10, got " + test1;
    
        int test2 = sumTo(1);
        assert test2 == 1 : "Expected 1, got " + test2;
        // DATA factorial [3 tests]: 5 -> 120L
        // TEST factorial: a small one, and the special case the comment mentions. The result is a long, so write big values with an L: 6L
        // TEST factorial: one too big for an int. This checks that you accumulate in a long.
        long test3 = factorial(5);
        assert test3 == 120L : "Expected 120L, got " + test3;

        long test4 = factorial(2);
        assert test4 == 2 : "Expected 2 , got " + test4;

        long test5 = factorial(13);
        assert test5 == 6227020800L : "Expected 6227020800L, got " + test5;

        long test6 = factorial(0);
        assert test6 == 1 : "Expected 1 , got " + test6;

        // DATA isPrime [4 tests]: 7 -> true
        // TEST isPrime: a prime and a non-prime.
        // TEST isPrime: the smallest prime, and the numbers below it.
        // TEST isPrime: the square of a prime, like 9 or 25. Which loop-condition mistake does this catch?
        boolean test7 = isPrime(7);
        assert test7 == true : "Expected true, got " + test7;
        
        boolean test8 = isPrime(9);
        assert test8 == false : "Expected false, got " + test8;

        boolean test9 = isPrime(3);
        assert test9 == true : "Expected true, got " + test9;

        boolean test10 = isPrime(1);
        assert test10 == false : "Expected false, got " + test10;
        
        // DATA countDigits [3 tests]: 12345 -> 5
        // TEST countDigits: a number with several digits.
        // TEST countDigits: zero and a negative number. Why are these the risky ones?
        
       // How many digits: 0 -> 1, 12345 -> 5, -42 -> 2 
        int test11 = countDigits(0);
        assert test11 == 1 : "Expected 1, got " + test11;

        
        int test12 = countDigits(12345);
        assert test12 == 5 : "Expected 5, got " + test12;

        int test13 = countDigits(-42);
        assert test13 == 2 : "Expected 2, got " + test13;
        // DATA multiples [2 tests]: (3, 4) -> "3 6 9 12"
        // TEST multiples: several multiples. Watch for a stray space at the end.
        // TEST multiples: a count of just one.
        // first `count` multiples of n separated by spaces: (3, 4) -> "3 6 9 12" 
       
        String test14 = multiples(3,4);
        assert test14.equals("3 6 9 12") : "Expected 3 6 9 12 got " + test14;

        String test15 = multiples(3,1);
        assert test15.equals("3") : "Expected 3 got " + test15;
        // DATA triangle [2 tests]: 3 -> "*\n**\n***"
        // TEST triangle: a small triangle, using \n between rows and none at the end.
        // TEST triangle: the smallest triangle.
        // /** A triangle of stars, rows separated by "\n" (no newline at the end): 3 -> "*\n**\n***". Use nested loops. */
        String test16 = triangle(3);
        assert test16.equals("*\n**\n***") : "Expected \n**\n***, got " + test16;

        String test17 = triangle(2);
        assert test17.equals("*\n**") : "Expected *\n**, got " + test17;

        // DATA collatzSteps [2 tests]: 6 -> 8
        // TEST collatzSteps: work through a small number on paper and count the steps.
        // TEST collatzSteps: a number that needs no steps.
        int test18 = collatzSteps(6);
        assert test18 == 8;

        int test19 = collatzSteps(1);
        assert test19 == 0;
        System.out.println("Ex04Loops: no assert failed.");
    }
}

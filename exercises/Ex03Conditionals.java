/*
 * Exercise 03: Conditionals
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Write your tests in main (hints are there), then run:  java -ea exercises/Ex03Conditionals.java
 *
 * Topics: if/else, &&, ||, the ternary operator, switch expressions, throwing exceptions
 */

public class Ex03Conditionals {

    /**
     * 90-100 -> 'A', 80-89 -> 'B', 70-79 -> 'C', 60-69 -> 'D', 0-59 -> 'F'.
     * Anything outside 0-100: throw new IllegalArgumentException("...")
     */
    static char letterGrade(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Failed");
        }
        if (score >= 90) {
            return 'A';
        } else if (score >= 80) {
            return 'B';
        } else if (score >= 70) {
            return 'C';
        } else if (score >= 60) {
            return 'D';
        }
        return 'F';
    }

    /** "FizzBuzz" if n is divisible by 3 and 5, "Fizz" if by 3, "Buzz" if by 5, otherwise the number as text. */
    static String fizzBuzz(int n) {
        if (n % 3 == 0 & n % 5 == 0) {
            return "FizzBuzz";
        } else if (n % 3 == 0) {
            return "Fizz";
        } else if (n % 5 == 0) {
            return "Buzz";
        } else {
            return String.valueOf(n);
        }
    }

    /** Leap years are divisible by 4, except years divisible by 100, unless they're also divisible by 400. */
    static boolean isLeapYear(int year) {
       if (year % 4 == 0) {
            if (year % 100 == 0) {
                if (year % 400 == 0) {
                    return true;
                } else {
                    return false;
                }
            }
            return true;
       }

       return false;
    }

    /**
     * Use a switch expression (case "SAT", "SUN" -> ...):
     * "SAT"/"SUN" -> "Weekend", "MON" to "FRI" -> "Weekday", anything else -> "Invalid". Ignore case.
     */
    static String dayType(String day) {
        return switch (day.toUpperCase()) {
        case "SAT", "SUN" -> "Weekend";
        case "MON", "TUE", "WED", "THU", "FRI" -> "Weekday";
        default -> "Invalid";
    };
    }

    /** The middle value of three ints (not the smallest, not the largest): (3, 1, 2) -> 2 */
    static int median(int a, int b, int c) {
        if (a <= b && a >= c || a >= b && a <= c) {
            return a;
        } else if (b <= a && b >= c || b >= a && b <= c) {
            return b;
        } return c;
        
    }

    /**
     * Shipping costs $5, but it's free for orders of $50 or more.
     * Express shipping adds $2, except members get express for free.
     */
    static double shippingCost(double orderTotal, boolean express, boolean member) {
        double shippingCost = 0.0;

        if (orderTotal < 50) {
            shippingCost += 5.0;
        }
        if (express == true) {
            if (member != true) {
                shippingCost += 2.0;
            }
        }
        return shippingCost;
    }

    public static void main(String[] args) {
        // Asserts are OFF unless you run with -ea. This stops you thinking tests passed when none ran.
        boolean on = false;
        assert on = true;
        if (!on) throw new IllegalStateException("Asserts are off. Run: java -ea exercises/Ex03Conditionals.java");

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
        

        // DATA letterGrade [4 tests]: 85 -> 'B'   (a char, so single quotes)
        // TEST letterGrade: bugs live at the edges. Test both sides of a cutoff, like the lowest B and the highest C.
        // TEST letterGrade: the lowest and highest scores allowed.
        // TEST letterGrade: a score just above the range and one just below (should throw).
        char A = letterGrade(91);
        assert A == 'A' : "Failed, expected A got " + A;

        char B = letterGrade(80);
        assert B == 'B' : "Failed, expected B got " + B;
        
        char C = letterGrade(79);
        assert C == 'C' : "Failed, expected C got " + C;

        char F = letterGrade(0);
        assert F == 'F' : "Failed, expected F got " + F;

        char high = letterGrade(100);
        assert high == 'A' : "Failed, expected A got " + high;
        

        try {    
            letterGrade(101);
            assert false : "Should have thrown 101";
        } catch (IllegalArgumentException e) {} 
        
        try {
            letterGrade(-1);
            assert false : "Should have thrown -1";
        } catch (IllegalArgumentException e) {}

        // DATA fizzBuzz [4 tests]: 7 -> "7"   (text, not an int)
        // TEST fizzBuzz: there are four different outcomes. One test each.
        // TEST fizzBuzz: which outcome is easiest to break by putting the ifs in the wrong order?
        /** "FizzBuzz" if n is divisible by 3 and 5, "Fizz" if by 3, "Buzz" if by 5, otherwise the number as text. */
        String test1 = fizzBuzz(15);
        assert test1.equals("FizzBuzz") : "Expected FizzBuzz, got " + test1;
        
        String test2 = fizzBuzz(3);
        assert test2.equals("Fizz") : "Expected Fizz, got " + test2;

        String test3 = fizzBuzz(5);
        assert test3.equals("Buzz") : "Expected Buzz, got " + test3;

        String test4 = fizzBuzz(13);
        assert test4.equals("13") : "Expected 13, got " + test4;

        // DATA isLeapYear [4 tests]: 2023 -> false
        // TEST isLeapYear: the rule has three parts, giving four kinds of year. Find one of each.
        /** Leap years are divisible by 4, except years divisible by 100, unless they're also divisible by 400. */
        boolean test5 = isLeapYear(2023);
        assert test5 == false : "Expected false, got " + test5;

        boolean test6 = isLeapYear(2028);
        assert test6 == true : "Expected true, got " + test6;

        boolean test7 = isLeapYear(2100);
        assert test7 == false : "Expected false, got " + test7;
        
        boolean test8 = isLeapYear(1900);
        assert test8 == false : "Expected false, got " + test8;

        boolean test9 = isLeapYear(2000);
        assert test9 == true : "Expected true, got " + test9;
        // DATA dayType [4 tests]: "MON" -> "Weekday"
        // TEST dayType: a weekend day, a weekday and nonsense.
        // TEST dayType: "Ignore case" is a promise, so test it.
        
        String test10 = dayType("MON");
        assert test10 == "Weekday" : "Expected Weekday, got " + test10;

        String test11 = dayType("SAT");
        assert test11 == "Weekend" : "Expected Weekend, got " + test11;

        String test12 = dayType("hat");
        assert test12 == "Invalid" : "Expected Invalid got" + test12;
        

        // DATA median [3 tests]: (3, 1, 2) -> 2
        // TEST median: put the middle value in each of the three positions.
        // TEST median: what if two of the values are the same?
        /** The middle value of three ints (not the smallest, not the largest): (3, 1, 2) -> 2 */
        int test13 = median(2, 1, 3);
        assert test13 == 2 : "Expected 2 got " + test13;

        int test14 = median(1,2,3);
        assert test14 == 2 : "Expected 2 got " + test14;

        int test15 = median(1,3,2);
        assert test15 == 2 : "Expected 2 got " + test15;
        
        int test16 = median(1,2,2);
        assert test16 == 2 : "Expected 2 got " + test16;
        /// DATA shippingCost [4 tests]: (20.0, false, false) -> 5.0
        // TEST shippingCost: orders below, above and exactly at the free-shipping limit.
        // TEST shippingCost: express for a member and for a non-member. Can you cover all the combinations?
        double test17 = shippingCost(20.0, false, false);
        assert test17 == 5.0 : "Expected 5.0, got " + test17;

        double test18 = shippingCost(50.0, false, false);
        assert test18 == 0.0 : "Expected 0.0, got " + test18;

        double test19 = shippingCost(55.0, false, false);
        assert test19 == 0.0 : "Expected 0.0, got " + test19;
        // Shipping costs $5, but it's free for orders of $50 or more.
        // Express shipping adds $2, except members get express for free.
        double test20 = shippingCost(25.0, true, false);
        assert test20 == 7.0 : "Expected 7.0, got " + test20;

        double test21 = shippingCost(55.0, true, true);
        assert test21 == 0.0 : "Expected 0.0, got " + test21;
        
        System.out.println("Ex03Conditionals: no assert failed.");
    }
}

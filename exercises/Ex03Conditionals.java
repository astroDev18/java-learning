/*
 * Exercise 03: Conditionals
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Run the checks with  ./check 03  (or F5 in Neovim) until everything passes.
 *
 * Topics: if/else, &&, ||, the ternary operator, switch expressions, throwing exceptions
 */
public class Ex03Conditionals {

    /**
     * 90-100 -> 'A', 80-89 -> 'B', 70-79 -> 'C', 60-69 -> 'D', 0-59 -> 'F'.
     * Anything outside 0-100: throw new IllegalArgumentException("...")
     */
    static char letterGrade(int score) {
        throw new UnsupportedOperationException("TODO");
    }

    /** "FizzBuzz" if n is divisible by 3 and 5, "Fizz" if by 3, "Buzz" if by 5, otherwise the number as text. */
    static String fizzBuzz(int n) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Leap years are divisible by 4, except years divisible by 100, unless they're also divisible by 400. */
    static boolean isLeapYear(int year) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Use a switch expression (case "SAT", "SUN" -> ...):
     * "SAT"/"SUN" -> "Weekend", "MON" to "FRI" -> "Weekday", anything else -> "Invalid". Ignore case.
     */
    static String dayType(String day) {
        throw new UnsupportedOperationException("TODO");
    }

    /** The middle value of three ints (not the smallest, not the largest): (3, 1, 2) -> 2 */
    static int median(int a, int b, int c) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Shipping costs $5, but it's free for orders of $50 or more.
     * Express shipping adds $2, except members get express for free.
     */
    static double shippingCost(double orderTotal, boolean express, boolean member) {
        throw new UnsupportedOperationException("TODO");
    }

    public static void main(String[] args) {
        Check.eq("letterGrade(95)", 'A', () -> letterGrade(95));
        Check.eq("letterGrade(80)", 'B', () -> letterGrade(80));
        Check.eq("letterGrade(59)", 'F', () -> letterGrade(59));
        Check.throwsEx("letterGrade(101) throws", IllegalArgumentException.class, () -> letterGrade(101));
        Check.throwsEx("letterGrade(-1) throws", IllegalArgumentException.class, () -> letterGrade(-1));
        Check.eq("fizzBuzz(9)", "Fizz", () -> fizzBuzz(9));
        Check.eq("fizzBuzz(10)", "Buzz", () -> fizzBuzz(10));
        Check.eq("fizzBuzz(30)", "FizzBuzz", () -> fizzBuzz(30));
        Check.eq("fizzBuzz(7)", "7", () -> fizzBuzz(7));
        Check.eq("isLeapYear(2024)", true, () -> isLeapYear(2024));
        Check.eq("isLeapYear(1900)", false, () -> isLeapYear(1900));
        Check.eq("isLeapYear(2000)", true, () -> isLeapYear(2000));
        Check.eq("isLeapYear(2023)", false, () -> isLeapYear(2023));
        Check.eq("dayType(\"sat\")", "Weekend", () -> dayType("sat"));
        Check.eq("dayType(\"WED\")", "Weekday", () -> dayType("WED"));
        Check.eq("dayType(\"xyz\")", "Invalid", () -> dayType("xyz"));
        Check.eq("median(3, 1, 2)", 2, () -> median(3, 1, 2));
        Check.eq("median(5, 5, 1)", 5, () -> median(5, 5, 1));
        Check.eq("median(-1, 10, 4)", 4, () -> median(-1, 10, 4));
        Check.close("shippingCost(20, standard, non-member)", 5.0, () -> shippingCost(20, false, false));
        Check.close("shippingCost(60, standard, non-member)", 0.0, () -> shippingCost(60, false, false));
        Check.close("shippingCost(60, express, non-member)", 2.0, () -> shippingCost(60, true, false));
        Check.close("shippingCost(20, express, member)", 5.0, () -> shippingCost(20, true, true));
        Check.done();
    }
}

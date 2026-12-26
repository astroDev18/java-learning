import java.util.List;

/*
 * Exercise 13: Modern Java (records, enums, sealed types, pattern matching)
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Write your tests in main (hints are there), then run:  java -ea exercises/Ex13Modern.java
 *
 * Topics: records, compact constructors, enums with fields, sealed interfaces,
 *         switch with type patterns, record patterns and `when` guards
 */
public class Ex13Modern {

    /** A record gets a constructor, accessors x() and y(), equals, hashCode and toString for free. */
    record Point(int x, int y) {
        /** Manhattan distance from the origin: |x| + |y| */
        int manhattan() {
            throw new UnsupportedOperationException("TODO");
        }
    }

    /** A compact constructor can validate a record's values. Throw IllegalArgumentException if min > max. */
    record Range(int min, int max) {
        Range {
            // TODO: validate min and max here
        }

        /** True if n is between min and max, inclusive. */
        boolean contains(int n) {
            throw new UnsupportedOperationException("TODO");
        }
    }

    /** An enum can have fields, a constructor and methods. */
    enum Coin {
        PENNY(1), NICKEL(5), DIME(10), QUARTER(25);

        private final int cents;

        Coin(int cents) {
            this.cents = cents;
        }

        int cents() {
            return cents;
        }

        /** The coin worth exactly `cents`, or throw IllegalArgumentException. Hint: loop over values() */
        static Coin fromCents(int cents) {
            throw new UnsupportedOperationException("TODO");
        }
    }

    /** Total value of the coins, in cents. */
    static int total(List<Coin> coins) {
        throw new UnsupportedOperationException("TODO");
    }

    /** `sealed` lists every allowed subtype, so a switch over Shape needs no default. */
    sealed interface Shape permits Circle, Square, Rect {}

    record Circle(double radius) implements Shape {}

    record Square(double side) implements Shape {}

    record Rect(double width, double height) implements Shape {}

    /**
     * Area using a switch with patterns, for example:
     *   case Circle c -> Math.PI * c.radius() * c.radius();
     *   case Rect(double w, double h) -> w * h;
     */
    static double area(Shape shape) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Describe any object with a pattern-matching switch:
     *   null             -> "null"            (case null -> ...)
     *   negative Integer -> "negative int -5" (case Integer i when i < 0 -> ...)
     *   other Integer    -> "int 42"
     *   String           -> "string of length 3"
     *   Point            -> "point at (1, 2)"  (try a record pattern: case Point(int x, int y))
     *   anything else    -> "something else"
     */
    static String describe(Object o) {
        throw new UnsupportedOperationException("TODO");
    }

    public static void main(String[] args) {
        // Asserts are OFF unless you run with -ea. This stops you thinking tests passed when none ran.
        boolean on = false;
        assert on = true;
        if (!on) throw new IllegalStateException("Asserts are off. Run: java -ea exercises/Ex13Modern.java");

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

        // DATA manhattan [2 tests]: new Point(3, 4).manhattan() -> 7
        // TEST Point.manhattan: include a negative coordinate. Why?
        // TEST Point: records give you equals and toString for free. Write a test that shows it.

        // DATA contains [4 tests]: new Range(1, 10).contains(5) -> true
        // TEST Range.contains: both ends (the comment says inclusive), and just outside each end.
        // TEST Range: min bigger than max should throw. What about min equal to max?

        // DATA fromCents [2 tests]: 10 -> Coin.DIME
        // TEST Coin.fromCents: a value that matches a coin, and one that doesn't.

        // DATA total [2 tests]: List.of(Coin.DIME, Coin.PENNY) -> 11
        // TEST total: several coins, including a repeat.
        // TEST total: an empty list.

        // DATA area [3 tests]: new Square(2.0) -> 4.0
        // TEST area: one test per shape. For Rect, use different sides.

        // DATA describe [6 tests]: "abc" -> "string of length 3"
        // TEST describe: the comment lists six outcomes. One test each.
        // TEST describe: which value sits on the border between "negative int" and "int"?

        System.out.println("Ex13Modern: no assert failed.");
    }
}

import java.util.List;

/*
 * Exercise 13: Modern Java (records, enums, sealed types, pattern matching)
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Run the checks with  ./check 13  (or F5 in Neovim) until everything passes.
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
        Check.eq("Point(3, -4).manhattan()", 7, () -> new Point(3, -4).manhattan());
        Check.eq("records get equals for free", true, () -> new Point(1, 2).equals(new Point(1, 2)));
        Check.eq("records get toString for free", "Point[x=1, y=2]", () -> new Point(1, 2).toString());
        Check.eq("Range(1, 5).contains(5)", true, () -> new Range(1, 5).contains(5));
        Check.eq("Range(1, 5).contains(6)", false, () -> new Range(1, 5).contains(6));
        Check.throwsEx("Range(5, 1) throws", IllegalArgumentException.class, () -> new Range(5, 1));
        Check.eq("Coin.fromCents(10)", Coin.DIME, () -> Coin.fromCents(10));
        Check.throwsEx("Coin.fromCents(3) throws", IllegalArgumentException.class, () -> Coin.fromCents(3));
        Check.eq("total(QUARTER, QUARTER, DIME, PENNY)", 61,
                () -> total(List.of(Coin.QUARTER, Coin.QUARTER, Coin.DIME, Coin.PENNY)));
        Check.close("area(Circle(1))", Math.PI, () -> area(new Circle(1)));
        Check.close("area(Square(3))", 9, () -> area(new Square(3)));
        Check.close("area(Rect(2, 3))", 6, () -> area(new Rect(2, 3)));
        Check.eq("describe(42)", "int 42", () -> describe(42));
        Check.eq("describe(-5)", "negative int -5", () -> describe(-5));
        Check.eq("describe(\"abc\")", "string of length 3", () -> describe("abc"));
        Check.eq("describe(new Point(1, 2))", "point at (1, 2)", () -> describe(new Point(1, 2)));
        Check.eq("describe(null)", "null", () -> describe(null));
        Check.eq("describe(3.5)", "something else", () -> describe(3.5));
        Check.done();
    }
}

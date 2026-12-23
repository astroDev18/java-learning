import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/*
 * Exercise 07: Classes and objects
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Run the checks with  ./check 07  (or F5 in Neovim) until everything passes.
 *
 * Topics: fields, constructors, encapsulation (private + getters), validation,
 *         toString, equals and hashCode
 */
public class Ex07Classes {

    /**
     * A simple bank account.
     *  - The opening balance can't be negative (throw IllegalArgumentException).
     *  - deposit and withdraw reject amounts of 0 or less with IllegalArgumentException.
     *  - withdraw also throws IllegalArgumentException if there isn't enough money.
     *  - toString() looks like: Account[Ada, $100.00]
     */
    static class BankAccount {
        // TODO: add private fields for the owner and the balance

        BankAccount(String owner, double openingBalance) {
            throw new UnsupportedOperationException("TODO");
        }

        String getOwner() {
            throw new UnsupportedOperationException("TODO");
        }

        double getBalance() {
            throw new UnsupportedOperationException("TODO");
        }

        void deposit(double amount) {
            throw new UnsupportedOperationException("TODO");
        }

        void withdraw(double amount) {
            throw new UnsupportedOperationException("TODO");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("TODO");
        }
    }

    /**
     * An immutable 2D point (the fields are final and there are no setters).
     * Two points are equal when their x and y match. If you override equals you
     * MUST override hashCode too, or HashSet and HashMap will misbehave.
     */
    static final class Point {
        private final int x;
        private final int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        int x() { return x; }

        int y() { return y; }

        /** Straight-line distance. Hint: Math.hypot or Math.sqrt */
        double distanceTo(Point other) {
            throw new UnsupportedOperationException("TODO");
        }

        /** Points are immutable, so return a NEW point moved by (dx, dy). */
        Point translate(int dx, int dy) {
            throw new UnsupportedOperationException("TODO");
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("TODO");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        Check.eq("new account has the opening balance", 100.0, () -> new BankAccount("Ada", 100).getBalance());
        Check.eq("getOwner()", "Ada", () -> new BankAccount("Ada", 100).getOwner());
        Check.eq("deposit(50)", 150.0, () -> {
            BankAccount a = new BankAccount("Ada", 100);
            a.deposit(50);
            return a.getBalance();
        });
        Check.eq("withdraw(30)", 70.0, () -> {
            BankAccount a = new BankAccount("Ada", 100);
            a.withdraw(30);
            return a.getBalance();
        });
        Check.throwsEx("withdraw more than the balance", IllegalArgumentException.class,
                () -> new BankAccount("Ada", 10).withdraw(20));
        Check.throwsEx("deposit a negative amount", IllegalArgumentException.class,
                () -> new BankAccount("Ada", 10).deposit(-5));
        Check.throwsEx("negative opening balance", IllegalArgumentException.class,
                () -> new BankAccount("Ada", -1));
        Check.eq("toString()", "Account[Ada, $100.00]", () -> new BankAccount("Ada", 100).toString());

        Check.close("distance (0,0) to (3,4)", 5.0, () -> new Point(0, 0).distanceTo(new Point(3, 4)));
        Check.eq("(1,2).translate(2, 2) is (3,4)", List.of(3, 4), () -> {
            Point p = new Point(1, 2).translate(2, 2);
            return List.of(p.x(), p.y());
        });
        Check.eq("translate doesn't change the original", List.of(1, 2), () -> {
            Point p = new Point(1, 2);
            p.translate(5, 5);
            return List.of(p.x(), p.y());
        });
        Check.eq("equal points are equal", true, () -> new Point(1, 2).equals(new Point(1, 2)));
        Check.eq("different points are not equal", false, () -> new Point(1, 2).equals(new Point(2, 1)));
        Check.eq("a point is not equal to null", false, () -> new Point(1, 2).equals(null));
        Check.eq("a HashSet keeps only one copy of equal points", 1, () -> {
            Set<Point> set = new HashSet<>();
            set.add(new Point(1, 2));
            set.add(new Point(1, 2));
            return set.size();
        });
        Check.done();
    }
}

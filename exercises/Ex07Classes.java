import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/*
 * Exercise 07: Classes and objects
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Write your tests in main (hints are there), then run:  java -ea exercises/Ex07Classes.java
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
        
        private String owner;
        private double balance;
        BankAccount(String owner, double openingBalance) {
            if (openingBalance < 0) {
                throw new IllegalArgumentException("Opening balance can't be negative");
            }
            this.owner = owner;
            balance = openingBalance;
        }

        String getOwner() {
            return owner;
        }

        double getBalance() {
            return balance;
        }

        void deposit(double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Deposit must be positive");
            }

            balance = balance + amount;
        }

        void withdraw(double amount) {
            if (amount > balance) {
                throw new IllegalArgumentException("Insuficcient funds for withdrawal");
            }

            if (amount <= 0) {
                throw new IllegalArgumentException("Withdraw amount must be positive");
            }


            balance = balance - amount;
        }
        // Account[Ada, $100.00]
        @Override
        public String toString() {
            return "Account[" + owner + ", $" + String.format("%.2f", balance) + "]"; 
        }
    }

    /**
     *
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
            double result = 0;
            result = Math.sqrt(((other.x - this.x)*(other.x-this.x)) + ((other.y - this.y)*(other.y-this.y)));
            return result;
        }

        /** Points are immutable, so return a NEW point moved by (dx, dy). */
        Point translate(int dx, int dy) {
            return new Point(x+dx, y+dy);
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Point)) return false;
            Point other = (Point) o;
           
            return other.x == this.x && other.y == this.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x,y);
        }
    }

    public static void main(String[] args) {
        // Asserts are OFF unless you run with -ea. This stops you thinking tests passed when none ran.
        boolean on = false;
        assert on = true;
        if (!on) throw new IllegalStateException("Asserts are off. Run: java -ea exercises/Ex07Classes.java");
            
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

        // DATA getOwner [1 test]: new BankAccount("Ada", 100.0), then getOwner() -> "Ada"
        // TEST BankAccount: a new account reports the owner and balance it was given.i
        BankAccount test = new BankAccount("Ada", 100.0);
        assert test.toString().equals("Account[Ada, $100.00]") : "Expected Ada but got " + test;

        // DATA deposit [3 tests]: start with 100.0, deposit(50.0), getBalance() -> 150.0
        BankAccount test2 = new BankAccount("Sam", 100.0);
        test2.deposit(50.0);
        assert test2.getBalance() == 150.00 : "Expected 150.00, got " + test2;
        // TEST BankAccount.deposit: create an account, deposit, then assert on the balance.
        // DATA withdraw [4 tests]: start with 100.0, withdraw(30.0), getBalance() -> 70.0
        
        BankAccount test3 = new BankAccount("Sam", 100.0);
        test3.withdraw(30.0);
        assert test3.getBalance() == 70.00 : "Expected 70.00, got " + test3;
        // TEST BankAccount.withdraw: a normal withdrawal, and one that takes out exactly everything.
        // TEST BankAccount: three methods can reject bad input. One should-have-thrown test for each rule in the comment. Don't forget 0.
        // DATA toString [1 test]: "Account[Ada, $100.00]"
        // TEST BankAccount.toString: match the format in the comment exactly, including the cents.

        // DATA distanceTo [1 test]: new Point(1, 1) to new Point(1, 4) -> 3.0
        double testDistanceTo = new Point(1,1).distanceTo(new Point (1,4));
        assert testDistanceTo == 3.0 : "Expected 3.0, got " + testDistanceTo;
        // TEST Point.distanceTo: choose points that make a right triangle you know. Doubles again, so how do you compare them?
        // DATA translate [2 tests]: new Point(1, 2).translate(3, 4) -> a Point with x 4 and y 6
        Point testTranslate = new Point(1,2).translate(3,4);
        assert testTranslate.x == 4: "Expectd Point 4, got " + testTranslate;

        Point testTranslate2 = new Point(1,2).translate(3,4);
        assert testTranslate2.y == 6 : "Expectd Point 6, got " + testTranslate;
        
        // TEST Point.translate: check both coordinates of the new point.
        // TEST Point.translate: points are immutable. Prove the original didn't move.
        // DATA equals [4 tests]: new Point(1, 2).equals(new Point(1, 2)) -> true
        // TEST Point.equals: two separate points with the same values, and two that differ (try swapping x and y).
        // TEST Point.equals: compare with null, and with something that isn't a Point.
        // DATA HashSet [1 test]: put points in a new HashSet<>(), then look at size()
        HashSet<Point> testHashSet = new HashSet<>();

        testHashSet.add(new Point(2,2));
        testHashSet.add(new Point(2,2));
        // TEST Point.hashCode: add two equal points to a HashSet. What should its size be?
        assert testHashSet.size() == 1 : "Size 1 expected, got " + testHashSet.size();

        assert (!new Point(1,1).equals(null)) : "Expected false, got";
        assert (!new Point(1,1).equals("Hi")) : "Expected false, got";
        System.out.println("Ex07Classes: no assert failed.");
    }
}

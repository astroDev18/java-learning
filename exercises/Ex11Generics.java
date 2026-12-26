import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/*
 * Exercise 11: Generics
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Write your tests in main (hints are there), then run:  java -ea exercises/Ex11Generics.java
 *
 * Topics: generic classes <T>, generic methods, bounded types (T extends Comparable<T>)
 */
public class Ex11Generics {

    /** A stack of any type, stored in an ArrayList. pop() and peek() on an empty stack throw IllegalStateException. */
    static class Stack<T> {
        private final List<T> items = new ArrayList<>();

        void push(T item) {
            throw new UnsupportedOperationException("TODO");
        }

        T pop() {
            throw new UnsupportedOperationException("TODO");
        }

        T peek() {
            throw new UnsupportedOperationException("TODO");
        }

        boolean isEmpty() {
            throw new UnsupportedOperationException("TODO");
        }

        int size() {
            throw new UnsupportedOperationException("TODO");
        }
    }

    /** Two values that can have different types. */
    static class Pair<A, B> {
        private final A first;
        private final B second;

        Pair(A first, B second) {
            this.first = first;
            this.second = second;
        }

        A first() { return first; }

        B second() { return second; }

        /** A new Pair with the two values the other way round. Notice the return type. */
        Pair<B, A> swap() {
            throw new UnsupportedOperationException("TODO");
        }
    }

    /** The largest item. `T extends Comparable<T>` means you can call a.compareTo(b). Assume the list isn't empty. */
    static <T extends Comparable<T>> T maxOf(List<T> items) {
        throw new UnsupportedOperationException("TODO");
    }

    /** A list containing `item` n times. */
    static <T> List<T> repeat(T item, int n) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Swap keys and values: {a=1, b=2} -> {1=a, 2=b}. You can assume the values are all different. */
    static <K, V> Map<V, K> invert(Map<K, V> map) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Count the items that pass the test. Predicate<T> has one method: boolean test(T item). */
    static <T> int countIf(List<T> items, Predicate<T> test) {
        throw new UnsupportedOperationException("TODO");
    }

    public static void main(String[] args) {
        // Asserts are OFF unless you run with -ea. This stops you thinking tests passed when none ran.
        boolean on = false;
        assert on = true;
        if (!on) throw new IllegalStateException("Asserts are off. Run: java -ea exercises/Ex11Generics.java");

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

        // DATA pop [2 tests]: push "a", push "b", pop() -> "b"
        // TEST Stack: push a few items and pop one. Which should come out?
        // DATA peek [2 tests]: push "a", peek() -> "a"
        // TEST Stack.peek: how can you show that peek does NOT remove the item?
        // DATA isEmpty [3 tests]: new Stack<String>().isEmpty() -> true
        // TEST Stack.isEmpty: before a push, after a push, and after popping everything.
        // TEST Stack: pop and peek on an empty stack (should throw).

        // DATA swap [1 test]: new Pair<>("a", 1).swap() -> first 1, second "a"
        // TEST Pair.swap: use two different types, and check both values.

        // DATA maxOf [3 tests]: List.of(3, 9, 4) -> 9
        // TEST maxOf: a list of Integers, and a list of Strings. What does "largest" mean for a String?
        // TEST maxOf: a list whose largest item comes first, and one with only a single item.

        // DATA repeat [2 tests]: ("hi", 3) -> List.of("hi", "hi", "hi")
        // TEST repeat: a few copies, and zero copies.

        // DATA invert [1 test]: Map.of("a", 1, "b", 2) -> Map.of(1, "a", 2, "b")
        // TEST invert: a small map. Can you make the expected value with Map.of?

        // DATA countIf [2 tests]: (List.of(1, 2, 3, 4), n -> n > 2) -> 2
        // TEST countIf: a list and a lambda test, such as n -> n > 2
        // TEST countIf: a test that nothing passes.

        System.out.println("Ex11Generics: no assert failed.");
    }
}

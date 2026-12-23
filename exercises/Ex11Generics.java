import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/*
 * Exercise 11: Generics
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Run the checks with  ./check 11  (or F5 in Neovim) until everything passes.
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
        Check.eq("push 1, 2, 3 then pop", 3, () -> {
            Stack<Integer> s = new Stack<>();
            s.push(1);
            s.push(2);
            s.push(3);
            return s.pop();
        });
        Check.eq("peek doesn't remove (peek, size)", List.of(2, 2), () -> {
            Stack<Integer> s = new Stack<>();
            s.push(1);
            s.push(2);
            return List.of(s.peek(), s.size());
        });
        Check.eq("isEmpty before and after push", List.of(true, false), () -> {
            Stack<String> s = new Stack<>();
            boolean before = s.isEmpty();
            s.push("x");
            return List.of(before, s.isEmpty());
        });
        Check.throwsEx("pop on an empty stack", IllegalStateException.class, () -> new Stack<String>().pop());
        Check.eq("Pair(\"a\", 1).swap()", List.of(1, "a"), () -> {
            Pair<Integer, String> p = new Pair<>("a", 1).swap();
            return List.of(p.first(), p.second());
        });
        Check.eq("maxOf([3, 9, 2])", 9, () -> maxOf(List.of(3, 9, 2)));
        Check.eq("maxOf([pear, apple, zoo])", "zoo", () -> maxOf(List.of("pear", "apple", "zoo")));
        Check.eq("repeat(\"ab\", 3)", List.of("ab", "ab", "ab"), () -> repeat("ab", 3));
        Check.eq("repeat(1, 0)", List.of(), () -> repeat(1, 0));
        Check.eq("invert({a=1, b=2})", Map.of(1, "a", 2, "b"), () -> invert(Map.of("a", 1, "b", 2)));
        Check.eq("countIf([1..5], odd)", 3, () -> countIf(List.of(1, 2, 3, 4, 5), n -> n % 2 == 1));
        Check.eq("countIf(words, longer than 3)", 2,
                () -> countIf(List.of("a", "java", "is", "great"), w -> w.length() > 3));
        Check.done();
    }
}

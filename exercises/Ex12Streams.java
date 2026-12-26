import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/*
 * Exercise 12: Lambdas and streams
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Write your tests in main (hints are there), then run:  java -ea exercises/Ex12Streams.java
 *
 * Topics: lambdas, method references (String::length), Function, stream()
 *         filter / map / sorted / toList, mapToInt, Collectors
 *
 * Challenge: solve each one in a single stream expression, without loops.
 */
public class Ex12Streams {

    /** A record holds data. You'll write your own in the next exercise. */
    record Product(String name, String category, double price) {}

    /** Squares of the even numbers, in order: [1, 2, 3, 4] -> [4, 16]. Hint: filter, then map, then toList() */
    static List<Integer> evenSquares(List<Integer> nums) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Names that start with the letter (either case), sorted. */
    static List<String> namesStartingWith(List<String> names, char letter) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Total number of characters. Hint: mapToInt(String::length).sum() */
    static int totalLength(List<String> words) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Count words by their lowercased first letter: ["apple", "Avocado", "banana"] -> {a=2, b=1}.
     * Hint: Collectors.groupingBy(w -> ..., Collectors.counting())
     */
    static Map<Character, Long> countByFirstLetter(List<String> words) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Uppercase each word and join with ", ": ["java", "is", "fun"] -> "JAVA, IS, FUN". Hint: Collectors.joining */
    static String shout(List<String> words) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Apply f to x twice: applyTwice(n -> n * 3, 2) -> 18. A Function's method is called apply. */
    static int applyTwice(Function<Integer, Integer> f, int x) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Average price of the products in a category, or 0.0 if there are none. Hint: mapToDouble, average, orElse */
    static double averagePrice(List<Product> products, String category) {
        throw new UnsupportedOperationException("TODO");
    }

    public static void main(String[] args) {
        // Asserts are OFF unless you run with -ea. This stops you thinking tests passed when none ran.
        boolean on = false;
        assert on = true;
        if (!on) throw new IllegalStateException("Asserts are off. Run: java -ea exercises/Ex12Streams.java");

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

        // DATA evenSquares [2 tests]: List.of(1, 2, 3, 4) -> List.of(4, 16)
        // TEST evenSquares: a mix of odd and even numbers. Order matters.
        // TEST evenSquares: a list with no even numbers.

        // DATA namesStartingWith [2 tests]: (List.of("Bob", "Ann"), 'a') -> List.of("Ann")
        // TEST namesStartingWith: names in both cases, given out of order.
        // TEST namesStartingWith: sorted() puts capitals before lowercase. Include names that show this.

        // DATA totalLength [2 tests]: List.of("hi", "you") -> 5
        // TEST totalLength: a few words, and an empty list.

        // DATA countByFirstLetter [1 test]: List.of("apple", "banana") -> Map.of('a', 1L, 'b', 1L)
        // TEST countByFirstLetter: words sharing a letter in different cases. Counts are Longs and keys are chars: Map.of('a', 2L)

        // DATA shout [2 tests]: List.of("java", "is", "fun") -> "JAVA, IS, FUN"
        // TEST shout: several words. Check there's no comma at the end.
        // TEST shout: a single word.

        // DATA applyTwice [1 test]: (n -> n * 3, 2) -> 18
        // TEST applyTwice: a function where applying it once and twice give clearly different answers.

        // DATA averagePrice [2 tests]: (List.of(new Product("Pen", "office", 2.0)), "office") -> 2.0
        // TEST averagePrice: build a List<Product> with two categories: new Product("Pen", "office", 2.0)
        // TEST averagePrice: a category with no products.

        System.out.println("Ex12Streams: no assert failed.");
    }
}

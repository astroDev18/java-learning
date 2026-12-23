import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/*
 * Exercise 12: Lambdas and streams
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Run the checks with  ./check 12  (or F5 in Neovim) until everything passes.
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
        Check.eq("evenSquares([1..6])", List.of(4, 16, 36), () -> evenSquares(List.of(1, 2, 3, 4, 5, 6)));
        Check.eq("namesStartingWith([bob, Alice, adam, Carl], 'a')", List.of("Alice", "adam"),
                () -> namesStartingWith(List.of("bob", "Alice", "adam", "Carl"), 'a'));
        Check.eq("totalLength([hi, there])", 7, () -> totalLength(List.of("hi", "there")));
        Check.eq("countByFirstLetter([apple, Avocado, banana])", Map.of('a', 2L, 'b', 1L),
                () -> countByFirstLetter(List.of("apple", "Avocado", "banana")));
        Check.eq("shout([java, is, fun])", "JAVA, IS, FUN", () -> shout(List.of("java", "is", "fun")));
        Check.eq("applyTwice(n -> n * 3, 2)", 18, () -> applyTwice(n -> n * 3, 2));
        Check.eq("applyTwice(n -> n + 10, 0)", 20, () -> applyTwice(n -> n + 10, 0));
        List<Product> products = List.of(
                new Product("Pen", "office", 2.0),
                new Product("Desk", "office", 150.0),
                new Product("Apple", "food", 1.0));
        Check.close("averagePrice(office)", 76.0, () -> averagePrice(products, "office"));
        Check.close("averagePrice(toys)", 0.0, () -> averagePrice(products, "toys"));
        Check.done();
    }
}

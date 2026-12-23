import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/*
 * Exercise 09: Collections
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Run the checks with  ./check 09  (or F5 in Neovim) until everything passes.
 *
 * Topics: List/ArrayList, Set/HashSet/TreeSet, Map/HashMap, Deque as a stack
 */
public class Ex09Collections {

    /**
     * Count each word, lowercased. Words are split on anything that isn't a letter:
     * "The cat and the hat" -> {the=2, cat=1, and=1, hat=1}.
     * Hint: text.toLowerCase().split("[^a-z]+"), and map.merge(word, 1, Integer::sum) or getOrDefault.
     */
    static Map<String, Integer> wordCounts(String text) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Remove duplicates and sort: [3, 1, 3, 2] -> [1, 2, 3]. Hint: TreeSet keeps things sorted. */
    static List<Integer> uniqueSorted(List<Integer> nums) {
        throw new UnsupportedOperationException("TODO");
    }

    /** The first character that appears a second time, or null if none: "abcbad" -> 'b'. Hint: a HashSet of seen characters. */
    static Character firstRepeated(String s) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Group words by length, keeping their order: ["hi", "yes", "no", "cat"] -> {2=[hi, no], 3=[yes, cat]} */
    static Map<Integer, List<String>> groupByLength(List<String> words) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Are the brackets balanced? "([]{})" -> true, "([)]" -> false, "((" -> false. Ignore other characters.
     * Hint: Deque<Character> stack = new ArrayDeque<>(); push openers, pop and compare on closers.
     */
    static boolean isBalanced(String s) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Find indexes i < j where nums[i] + nums[j] == target. Return List.of(i, j), or an empty list.
     * Try it with two nested loops first, then in ONE pass using a HashMap of value -> index.
     */
    static List<Integer> twoSum(int[] nums, int target) {
        throw new UnsupportedOperationException("TODO");
    }

    public static void main(String[] args) {
        Check.eq("wordCounts(\"The cat and the hat\")", Map.of("the", 2, "cat", 1, "and", 1, "hat", 1),
                () -> wordCounts("The cat and the hat"));
        Check.eq("wordCounts(\"Hi! hi, HI.\")", Map.of("hi", 3), () -> wordCounts("Hi! hi, HI."));
        Check.eq("wordCounts(\"\")", Map.of(), () -> wordCounts(""));
        Check.eq("uniqueSorted([3, 1, 3, 2])", List.of(1, 2, 3), () -> uniqueSorted(List.of(3, 1, 3, 2)));
        Check.eq("firstRepeated(\"abcbad\")", 'b', () -> firstRepeated("abcbad"));
        Check.eq("firstRepeated(\"abc\")", null, () -> firstRepeated("abc"));
        Check.eq("groupByLength([hi, yes, no, cat])", Map.of(2, List.of("hi", "no"), 3, List.of("yes", "cat")),
                () -> groupByLength(List.of("hi", "yes", "no", "cat")));
        Check.eq("isBalanced(\"([]{})\")", true, () -> isBalanced("([]{})"));
        Check.eq("isBalanced(\"([)]\")", false, () -> isBalanced("([)]"));
        Check.eq("isBalanced(\"((\")", false, () -> isBalanced("(("));
        Check.eq("isBalanced(\"f(a[1]) { }\")", true, () -> isBalanced("f(a[1]) { }"));
        Check.eq("twoSum({2, 7, 11, 15}, 9)", List.of(0, 1), () -> twoSum(new int[] {2, 7, 11, 15}, 9));
        Check.eq("twoSum({3, 2, 4}, 6)", List.of(1, 2), () -> twoSum(new int[] {3, 2, 4}, 6));
        Check.eq("twoSum({1, 2}, 10)", List.of(), () -> twoSum(new int[] {1, 2}, 10));
        Check.done();
    }
}

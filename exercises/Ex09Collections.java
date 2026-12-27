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
 * Write your tests in main (hints are there), then run:  java -ea exercises/Ex09Collections.java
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
        String[]  words = text.toLowerCase().split("[^a-z]+");

        HashMap<String, Integer> lookup = new HashMap<>();

        for (int i = 0; i<words.length;i++) {
           lookup.put(words[i],lookup.getOrDefault(words[i], 0)+1);
        }
        return lookup;

    }

    /** Remove duplicates and sort: [3, 1, 3, 2] -> [1, 2, 3]. Hint: TreeSet keeps things sorted. */
    static List<Integer> uniqueSorted(List<Integer> nums) {
        Set<Integer> memory = new TreeSet<>(nums);

       List<Integer> result = new ArrayList<>(memory); 

       return result;
    }

    /** The first character that appears a second time, or null if none: "abcbad" -> 'b'. Hint: a HashSet of seen characters. */
    static Character firstRepeated(String s) {
        HashSet<Character> mem = new HashSet<>();

        String res = s.replaceAll("[^a-z A-Z]+", "");
        for (int i = 0; i<res.length(); i++) {
            
            if (mem.contains(res.charAt(i))) {
                return res.charAt(i);
            }
            mem.add(res.charAt(i));
        }
        return null;
    }

    /** Group words by length, keeping their order: ["hi", "yes", "no", "cat"] -> {2=[hi, no], 3=[yes, cat]} */
    static Map<Integer, List<String>> groupByLength(List<String> words) {
        HashMap<Integer, List<String>> group = new HashMap<>();
            for (String w : words) {
               List<String> r = group.getOrDefault(w.length(), new ArrayList<>());
               r.add(w);
               group.put(w.length(), r);
            }
            System.out.println(group);
            return group;
        }

    /**
     * Are the brackets balanced? "([]{})" -> true, "([)]" -> false, "((" -> false. Ignore other characters.
     * Hint: Deque<Character> stack = new ArrayDeque<>(); push openers, pop and compare on closers.
     */
    static boolean isBalanced(String s) {
        String open = "([{";
        Deque<Character> stack = new ArrayDeque<>();
        Map<Character, Character> mem = Map.of('}','{',']','[', ')','(');

        for (int i = 0; i < s.length(); i++) {
            
           if (open.indexOf(s.charAt(i)) != -1) {
                stack.push(s.charAt(i));    
           } else {
               if (stack.isEmpty()) {
                  return false;
               }
            if (mem.get(s.charAt(i)) != stack.pop()) {
                return false;
            
           }}
       }
       if (stack.isEmpty()) {
           return true;
       } else {
        return false;
       }
    }

    /**
     * Find indexes i < j where nums[i] + nums[j] == target. Return List.of(i, j), or an empty list.
     * Try it with two nested loops first, then in ONE pass using a HashMap of value -> index.
     */
    static List<Integer> twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> mem = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
              int dif = target - nums[i];
              if (mem.containsKey(nums[i])) {
                return List.of(i, mem.get(nums[i]));
              }
             mem.put(dif, i); 
        }

        return List.of();
    }

    public static void main(String[] args) {
        // Asserts are OFF unless you run with -ea. This stops you thinking tests passed when none ran.
        boolean on = false;
        assert on = true;
        if (!on) throw new IllegalStateException("Asserts are off. Run: java -ea exercises/Ex09Collections.java");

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

        // DATA wordCounts [3 tests]: "red blue red" -> Map.of("red", 2, "blue", 1)
        String data = "red blue red";
        Map<String, Integer> words = wordCounts(data);

        assert words.equals(Map.of("red", 2, "blue", 1)) : "Expected red: 2, blue: 1, got " + words;
        // TEST wordCounts: a sentence with a repeated word. Compare with Map.of("word", 2, "other", 1)
        // TEST wordCounts: the same word in different cases and next to punctuation.
        // TEST wordCounts: an empty string, and text that STARTS with punctuation. Look at what split returns for these.

        // DATA uniqueSorted [1 test]: List.of(3, 1, 3, 2) -> List.of(1, 2, 3)
        List<Integer> nums = List.of(3,1,3,2);

        List<Integer> sorted = uniqueSorted(nums);

        assert sorted.equals(List.of(1,2,3)) : "Expected 1,2,3, got " + sorted;
        // TEST uniqueSorted: a list with duplicates that is also out of order.
        List<Integer> nums2 = List.of(3,2,1,3);

        List<Integer> sorted2 = uniqueSorted(nums2);
        assert sorted2.equals(List.of(1,2,3)) : "Expected 1,2,3 got " + sorted2;
        // DATA firstRepeated [2 tests]: "abcbad" -> 'b'
        // TEST firstRepeated: a string where two letters repeat. Which one comes second soonest?
        // TEST firstRepeated: no repeats at all.
        String letters = "abcbad";
        Character result5 = firstRepeated(letters);
        assert result5 == 'b' : "Expected b got " + result5;
        // DATA groupByLength [1 test]: List.of("hi", "yes", "no") -> Map.of(2, List.of("hi", "no"), 3, List.of("yes"))
        // TEST groupByLength: at least two words of the same length, to check that order is kept.
        //

        Map<Integer,List<String>> f = groupByLength(List.of("hi", "yes","no"));
        assert f.equals(Map.of(2, List.of("hi","no"),3, List.of("yes")));
        // DATA isBalanced [4 tests]: "([]{})" -> true
        // TEST isBalanced: nested brackets of different kinds, and brackets mixed with other characters.
        // TEST isBalanced: three different ways to fail: wrong order, never closed, and closed without being opened.
        String b = "{([}(]]";
        boolean r = isBalanced(b);

        assert r == false : "Expected false, got " + r;
        
        
        String b1 = "{([])}";
        boolean r2 = isBalanced(b1);

        assert r2 == true : "Expected true, got " + r2;

        String b2 = "}";
        boolean r3 = isBalanced(b2);

        assert r3 == false : "Expected true, got " + r3;
        // DATA twoSum [3 tests]: (new int[] {2, 7, 11, 15}, 9) -> List.of(0, 1)
        // TEST twoSum: a pair that isn't at the start of the array.
        // TEST twoSum: a case where using the same element twice would give a wrong answer.
        // TEST twoSum: no pair exists.
        int[] nums3 = {3,3};
        List<Integer> res = twoSum(nums3, 6);
        assert res.equals(List.of(1,0)) : "Expected 1,0, got " + res;

        System.out.println("Ex09Collections: no assert failed.");
    }
}

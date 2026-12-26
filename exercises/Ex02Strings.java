/*
 * Exercise 02: Strings
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Write your tests in main (hints are there), then run:  java -ea exercises/Ex02Strings.java
 *
 * Topics: charAt, length, substring, indexOf, StringBuilder, equals vs ==
 */
public class Ex02Strings {

    /** "hello" -> "olleh". Try it with a loop first, then look up StringBuilder.reverse(). */
    /*
    static String reverse(String s) {
        String rev = "";
        for (int i = s.length()-1;i >= 0;i--) {        
            rev += s.charAt(i);
        }
        return rev;
    }
    */

    static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    /** Count the vowels a, e, i, o, u in either case. */
    static int countVowels(String s) {
        int count = 0;
        String vowels = "aeiouAEIOU";
        for (int i=0;i<s.length();i++) {

            char c = s.charAt(i);

            if (vowels.indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }

    /** Palindrome check that ignores case and anything that isn't a letter: "A man, a plan, a canal: Panama" -> true */
    static boolean isPalindrome(String s) {
        StringBuilder clean = new StringBuilder();

        for (int i=0; i<s.length();i++) {
            char c = s.charAt(i);

            if (Character.isLetter(c)) {
                clean.append(Character.toLowerCase(c));
            }
        }
            int left = 0;
            int right = clean.length()-1;
        
            while (left < right) {
                if (clean.charAt(left) != clean.charAt(right)) {
                    return false;
                }
                left++;
                right--;
            }
            return true;
    }

    /** "the quick brown fox" -> "The Quick Brown Fox". Words are separated by single spaces. */
    static String capitalizeWords(String s) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char space = ' ';

            if (i == 0 || s.charAt(i-1) == space) {
                result.append(Character.toUpperCase(s.charAt(i)));
            } else {
                result.append(s.charAt(i));
            }
        }
        return result.toString();
    }

    /** How many times `part` appears in `text`, not overlapping: ("banana", "an") -> 2. Hint: indexOf(str, fromIndex) */
    static int countOccurrences(String text, String part) {
        int i = text.indexOf(part);
        int count = 0;

        while (i != -1) {
            count++;
            i = text.indexOf(part, i+part.length());
        }
        return count;
    }

    /** True if a and b have the same text, ignoring case. (Why doesn't == work for this?) */
    static boolean sameText(String a, String b) {
        StringBuilder clean = new StringBuilder();
        StringBuilder clean2 = new StringBuilder();

        for (int i = 0; i<a.length();i++) {
            clean.append(Character.toLowerCase(a.charAt(i)));
        }

        for (int i = 0; i<b.length();i++) {
            clean2.append(Character.toLowerCase(b.charAt(i)));
        }

        if (clean.toString().equals(clean2.toString())) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        // Asserts are OFF unless you run with -ea. This stops you thinking tests passed when none ran.
        boolean on = false;
        assert on = true;
        if (!on) throw new IllegalStateException("Asserts are off. Run: java -ea exercises/Ex02Strings.java");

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

        // DATA reverse [2 tests]: "cat" -> "tac"
        // TEST reverse: an ordinary word. Would a palindrome be a good choice here? Why not?
        String test1 = reverse("cat");
        assert test1.equals("tac") : "Expected tac Got " + test1;
        
        String test2 = reverse("hello");
        assert test2.equals("olleh") : "Expected olleh, Got " + test2;
        
        String test19 = reverse("");
        assert test19.equals("") : "Expected , got " + test19;
        // TEST reverse: the smallest possible string.

        // DATA countVowels [3 tests]: "banana" -> 3
        // TEST countVowels: a word with a mix of vowels and consonants, counted by hand.
        int test3 = countVowels("banana");
        assert test3 == 3 : "Failed, expected 3"; 
        // TEST countVowels: the comment says "either case". Prove it.
        // TEST countVowels: a string where the answer should be zero.
        int test4 = countVowels("nnnnn");
        assert test4 == 0 : "Failed, expected 0";
        
        int test20 = countVowels("AeIOu");
        assert test20 == 5 : "Failed, expected 5";

        // DATA isPalindrome [3 tests]: "level" -> true
        // TEST isPalindrome: a simple yes and a simple no.
        // TEST isPalindrome: a phrase with capitals, spaces and punctuation that should still count.
        
        boolean test5 = isPalindrome("level");
        assert test5 == true : "Failed, expected true, got " + test5;

        boolean test6 = isPalindrome("adjective");
        assert test6 == false : "Expected false, got" + test6;

        boolean test7 = isPalindrome("A man, a plan");
        assert test7 == false : "Expected false, got" + test7;

        boolean test8 = isPalindrome("A man, a plan, a canal: Panama");
        assert test8 == true : "Expected true, got " + test8;


        // DATA capitalizeWords [2 tests]: "good morning" -> "Good Morning"
        // TEST capitalizeWords: several words. Check the spaces survive too.
        // TEST capitalizeWords: just one word. Loops that look for spaces often break here.
        String test9 = capitalizeWords("good morning");
        assert test9.equals("Good Morning") : "Expected Good Morning, got " + test9;

        String test10 = capitalizeWords("go to school");
        assert test10.equals("Go To School") : "Expected Go To School, got " + test10;

        String test11 = capitalizeWords("hello");
        assert test11.equals("Hello") : "Expected Hello, got " + test11;
        

            // DATA countOccurrences [3 tests]: ("hello hello", "hello") -> 2
        // TEST countOccurrences: a part that appears more than once.
        // TEST countOccurrences: "not overlapping" is the tricky promise. Find a text where overlapping would give a different count.
        // TEST countOccurrences: a part that never appears.
        int test12 = countOccurrences("hello hello", "hello");
        assert test12 == 2 : "Expected 2, got " + test12;
        
        int test13 = countOccurrences("antant antant antant", "ant");
        assert test13 == 6 : "Expected 6, got " + test13;

        int test14 = countOccurrences("aaaaaaaa", "aa");
        assert test14 == 4 : "Expected 4, got " + test14;

        int test15 = countOccurrences("bin bin bin bin", "fat");
        assert test15 == 0 : "Expected 0, got " + test15;
        // DATA sameText [2 tests]: ("Java", "JAVA") -> true
        // TEST sameText: same letters, different case. Use new String("...") for one side so that == would be caught out.
        // TEST sameText: two different words.
        boolean sameText = sameText("hello", "Hello");
        assert sameText == true : "Expected true, got " + sameText;

        boolean sameText2 = sameText("oreilly", "apple");
        assert sameText2 == false : "Expected false, got " + sameText2;
         
        System.out.println("Ex02Strings: no assert failed.");
    }
}

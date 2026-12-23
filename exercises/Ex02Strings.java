/*
 * Exercise 02: Strings
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Run the checks with  ./check 02  (or F5 in Neovim) until everything passes.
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
        throw new UnsupportedOperationException("TODO");
    }

    /** "the quick brown fox" -> "The Quick Brown Fox". Words are separated by single spaces. */
    static String capitalizeWords(String s) {
        throw new UnsupportedOperationException("TODO");
    }

    /** How many times `part` appears in `text`, not overlapping: ("banana", "an") -> 2. Hint: indexOf(str, fromIndex) */
    static int countOccurrences(String text, String part) {
        throw new UnsupportedOperationException("TODO");
    }

    /** True if a and b have the same text, ignoring case. (Why doesn't == work for this?) */
    static boolean sameText(String a, String b) {
        throw new UnsupportedOperationException("TODO");
    }

    public static void main(String[] args) {
        Check.eq("reverse(\"hello\")", "olleh", () -> reverse("hello"));
        Check.eq("reverse(\"\")", "", () -> reverse(""));
        Check.eq("countVowels(\"Programming in Java\")", 6, () -> countVowels("Programming in Java"));
        Check.eq("countVowels(\"AEIOU\")", 5, () -> countVowels("AEIOU"));
        Check.eq("isPalindrome(\"racecar\")", true, () -> isPalindrome("racecar"));
        Check.eq("isPalindrome(\"A man, a plan, a canal: Panama\")", true,
                () -> isPalindrome("A man, a plan, a canal: Panama"));
        Check.eq("isPalindrome(\"Java\")", false, () -> isPalindrome("Java"));
        Check.eq("capitalizeWords(\"the quick brown fox\")", "The Quick Brown Fox",
                () -> capitalizeWords("the quick brown fox"));
        Check.eq("capitalizeWords(\"java\")", "Java", () -> capitalizeWords("java"));
        Check.eq("countOccurrences(\"banana\", \"an\")", 2, () -> countOccurrences("banana", "an"));
        Check.eq("countOccurrences(\"aaaa\", \"aa\")", 2, () -> countOccurrences("aaaa", "aa"));
        Check.eq("countOccurrences(\"java\", \"x\")", 0, () -> countOccurrences("java", "x"));
        Check.eq("sameText(new String(\"Hello\"), \"hello\")", true, () -> sameText(new String("Hello"), "hello"));
        Check.eq("sameText(\"Hello\", \"World\")", false, () -> sameText("Hello", "World"));
        Check.done();
    }
}

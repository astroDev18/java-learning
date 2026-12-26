/*
 * Exercise 01: Variables, types and operators
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Write your tests in main (hints are there), then run:  java -ea exercises/Ex01Basics.java
 *
 * Topics: int vs double, integer division, the % operator, casting, String.format
 */
public class Ex01Basics {

    /** Convert Celsius to Fahrenheit: F = C * 9/5 + 32 */
    static double celsiusToFahrenheit(double celsius) {
        double F = celsius * 9/5 + 32;
        return F;
    }

    /** True if n is even. Hint: the % (remainder) operator. Must work for negative numbers too. */
    static boolean isEven(int n) {
        if (n % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    /** Average of three ints, as a double. Watch out: 5 / 3 is 1 in Java (integer division). */
    static double average(int a, int b, int c) {
        double x = (double) a + b + c;
        return x / 3;
    }

    /** Format a number of seconds as h:mm:ss, e.g. 3725 -> "1:02:05". Hint: String.format("%d:%02d:%02d", ...) */
    static String formatDuration(int totalSeconds) {
        return String.format("%d:%02d:%02d", totalSeconds / 3600, totalSeconds % 3600 / 60, totalSeconds % 60);
    }

    /** Round to 2 decimal places, e.g. 3.14159 -> 3.14. Hint: Math.round returns a long. */
    static double roundTo2(double x) {
        return Math.round(x * 100) / 100.0;
    }

    public static void main(String[] args) {
        // Asserts are OFF unless you run with -ea. This stops you thinking tests passed when none ran.
        boolean on = false;
        assert on = true;
        if (!on) throw new IllegalStateException("Asserts are off. Run: java -ea exercises/Ex01Basics.java");
        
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

        // DATA celsiusToFahrenheit [2 tests]: 25.0 -> 77.0
        // TEST celsiusToFahrenheit: use a temperature pair you know for certain. Why is == risky for doubles?
        // TEST celsiusToFahrenheit: does it hold below zero? There's one temperature that reads the same on both scales.
        double c = celsiusToFahrenheit(0);
        assert Math.abs(c - 32) < 0.001 : "Failed";

        double b = celsiusToFahrenheit(-40);
        assert Math.abs(b + 40) < 0.001 : "Failed";
        // DATA isEven [3 tests]: 8 -> true
        boolean d = isEven(9);
        assert d == false : "failed";
        
        boolean e = isEven(-9);
        assert e == false : "failed";

        boolean j = isEven(2);
        assert j == true : "failed";
        // TEST isEven: one number for each possible answer.
        // TEST isEven: the comment promises something about negative numbers. Hold it to that.
            
        
        // DATA average [2 tests]: (2, 4, 6) -> 4.0
        // TEST average: pick three numbers whose average is NOT whole. What bug would that catch?
        double avg = average(2,4,6);
        assert avg == 4.0 : "Failed";

        double avg2 = average(1,2,2);
        assert Math.abs(avg2 - 5.0 / 3.0) < 0.001 : "Failed";

        double avg3 = average(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
        assert Math.abs(avg3 - Integer.MAX_VALUE) < 0.001 : "Failed";
        // TEST average: what if the three ints are huge, close to Integer.MAX_VALUE? Work out the right answer by hand first.

        // DATA formatDuration [2 tests]: 3725 -> "1:02:05"
        // TEST formatDuration: a duration where the minutes or seconds need a leading zero.
        String s = formatDuration(3725);
        assert s.equals("1:02:05") : "got" + s;
        // TEST formatDuration: durations right at a boundary, just before and exactly on a full minute or hour.
        String s2 = formatDuration(3600);
        assert s2.equals("1:00:00") : "got" + s2;
        // DATA roundTo2 [2 tests]: 3.14159 -> 3.14
        // TEST roundTo2: one value that rounds down and one that rounds up.
        double r = roundTo2(3.14159);
        assert Math.abs(r - 3.14) < 0.001 : "Failed";

        double r2 = roundTo2(3.58931);
        assert Math.abs(r2 - 3.59) < 0.001 : "Failed";
        System.out.println("Ex01Basics: no assert failed.");
    }
}

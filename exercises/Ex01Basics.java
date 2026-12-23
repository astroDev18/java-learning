/*
 * Exercise 01: Variables, types and operators
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Run the checks with  ./check 01  (or F5 in Neovim) until everything passes.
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
        double x = a + b + c;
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
        Check.close("celsiusToFahrenheit(0)", 32.0, () -> celsiusToFahrenheit(0));
        Check.close("celsiusToFahrenheit(100)", 212.0, () -> celsiusToFahrenheit(100));
        Check.close("celsiusToFahrenheit(-40)", -40.0, () -> celsiusToFahrenheit(-40));
        Check.eq("isEven(4)", true, () -> isEven(4));
        Check.eq("isEven(7)", false, () -> isEven(7));
        Check.eq("isEven(-3)", false, () -> isEven(-3));
        Check.close("average(1, 2, 2)", 1.6667, () -> average(1, 2, 2));
        Check.close("average(90, 85, 77)", 84.0, () -> average(90, 85, 77));
        Check.eq("formatDuration(3725)", "1:02:05", () -> formatDuration(3725));
        Check.eq("formatDuration(59)", "0:00:59", () -> formatDuration(59));
        Check.close("roundTo2(3.14159)", 3.14, () -> roundTo2(3.14159));
        Check.close("roundTo2(2.0051)", 2.01, () -> roundTo2(2.0051));
        Check.done();
    }
}

/*
 * Exercise 05: Arrays
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Run the checks with  ./check 05  (or F5 in Neovim) until everything passes.
 *
 * Topics: creating arrays, indexing, .length, copying vs changing in place, 2D arrays
 */
public class Ex05Arrays {

    /** The largest value. You can assume the array isn't empty. */
    static int max(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }

    /** A NEW array with the elements in reverse order. Don't change the original array. */
    static int[] reversed(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Index of the first occurrence of target, or -1 if it isn't there. */
    static int indexOf(int[] nums, int target) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Rotate left by k into a new array: ({1,2,3,4,5}, 2) -> {3,4,5,1,2}. k can be bigger than the length. */
    static int[] rotateLeft(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Running totals: {1,2,3,4} -> {1,3,6,10} */
    static int[] prefixSums(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Swap rows and columns: {{1,2,3},{4,5,6}} -> {{1,4},{2,5},{3,6}} */
    static int[][] transpose(int[][] grid) {
        throw new UnsupportedOperationException("TODO");
    }

    public static void main(String[] args) {
        Check.eq("max({3, 9, 2})", 9, () -> max(new int[] {3, 9, 2}));
        Check.eq("max({-5, -2, -8})", -2, () -> max(new int[] {-5, -2, -8}));
        Check.eq("reversed({1, 2, 3})", new int[] {3, 2, 1}, () -> reversed(new int[] {1, 2, 3}));
        Check.eq("reversed() leaves the original alone", new int[] {1, 2, 3}, () -> {
            int[] original = {1, 2, 3};
            reversed(original);
            return original;
        });
        Check.eq("indexOf({4, 7, 7}, 7)", 1, () -> indexOf(new int[] {4, 7, 7}, 7));
        Check.eq("indexOf({4}, 9)", -1, () -> indexOf(new int[] {4}, 9));
        Check.eq("rotateLeft({1, 2, 3, 4, 5}, 2)", new int[] {3, 4, 5, 1, 2},
                () -> rotateLeft(new int[] {1, 2, 3, 4, 5}, 2));
        Check.eq("rotateLeft({1, 2, 3}, 4)", new int[] {2, 3, 1}, () -> rotateLeft(new int[] {1, 2, 3}, 4));
        Check.eq("prefixSums({1, 2, 3, 4})", new int[] {1, 3, 6, 10}, () -> prefixSums(new int[] {1, 2, 3, 4}));
        Check.eq("prefixSums({})", new int[] {}, () -> prefixSums(new int[] {}));
        Check.eq("transpose({{1, 2, 3}, {4, 5, 6}})", new int[][] {{1, 4}, {2, 5}, {3, 6}},
                () -> transpose(new int[][] {{1, 2, 3}, {4, 5, 6}}));
        Check.done();
    }
}

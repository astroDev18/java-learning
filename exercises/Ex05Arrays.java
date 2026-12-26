import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Exercise 05: Arrays and ArrayLists
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Write your tests in main (hints are there), then run:  java -ea exercises/Ex05Arrays.java
 *
 * Topics: creating arrays, indexing, .length, copying vs changing in place, 2D arrays,
 *         fixed-size arrays vs ArrayLists that grow and shrink
 */
public class Ex05Arrays {

    /** The largest value. You can assume the array isn't empty. */
    static int max(int[] nums) {
        int biggest = Integer.MIN_VALUE;
        
        for ( int i : nums) {
            if (i > biggest) {
                biggest = i;
            }
        }
        return biggest;
    }

    /** A NEW array with the elements in reverse order. Don't change the original array. */
    static int[] reversed(int[] nums) {
        int[] rev = new int[nums.length];
        int j = 0;
        for (int i = nums.length-1; i>=0;i--) {
            rev[j] = nums[i];
            j++;
        }
        return rev;
    }

    /** Index of the first occurrence of target, or -1 if it isn't there. */
    static int indexOf(int[] nums, int target) {
       int ind = -1;

       for (int i = 0; i<nums.length;i++) {
            if (nums[i] == target) {
                return i;
            }
       }
       return ind;
    }

    /** Rotate left by k into a new array: ({1,2,3,4,5}, 2) -> {3,4,5,1,2}. k can be bigger than the length. */
    static int[] rotateLeft(int[] nums, int k) {
        int[] result = new int[nums.length];
        
        for (int i = 0; i<nums.length;i++) {
            result[i] = nums[(i+k) % nums.length];
        }
        return result;
    }   

    /** Running totals: {1,2,3,4} -> {1,3,6,10} */
    static int[] prefixSums(int[] nums) {
        int[] result = new int[nums.length];
        int currSum = 0;
        for (int i = 0; i<nums.length;i++) {
            currSum += nums[i];
            result[i] = currSum;
        }
        return result;
    }

    /** Swap rows and columns: {{1,2,3},{4,5,6}} -> {{1,4},{2,5},{3,6}} */
    static int[][] transpose(int[][] grid) {
       int[][] result = new int[grid[0].length][grid.length]; 
       
       for (int r = 0; r < grid.length; r++) {
           for (int c = 0; c < grid[0].length; c++) {
                result[c][r] = grid[r][c];
           }
       }
       return result;
    }

    /*
     * Part 2: fixed size vs ArrayList. Solve the same problem both ways and compare the work.
     *
     *                    int[] a                      ArrayList<Integer> list
     *   create           new int[3]  (three 0s)       new ArrayList<>()  (empty)
     *   how many         a.length                     list.size()
     *   read / replace   a[i]  /  a[i] = 5            list.get(i)  /  list.set(i, 5)
     *   add / remove     can't: make a new array      list.add(5)  /  list.remove(i)
     *   holds            int                          Integer (an object; Java converts for you)
     *   compare          Arrays.equals(a, b)          list.equals(other)
     */

    /** ARRAY: a NEW array, one longer, with value at the end: ({1,2}, 3) -> {1,2,3}. Don't change the original. */
    static int[] appendArray(int[] nums, int value) {
        int[] result = new int[nums.length+1];
        for (int i = 0; i<nums.length; i++) {
            result[i] = nums[i];
        }
        result[nums.length] = value;

        return result;
    }

    /** ARRAYLIST: add value to the end of this same list. Nothing to return: why not, when appendArray has to? */
    static void appendList(ArrayList<Integer> nums, int value) {
        nums.add(value); 
    }

    /** ARRAY: only the even numbers, in order, with no spare 0s at the end. You need the size BEFORE you can fill it. */
    static int[] evensArray(int[] nums) {
        int count = 0;
        for (int i = 0; i<nums.length; i++) {
            if (nums[i] % 2 == 0) {
                count++;
            }
        }

        int[] evens = new int[count];

        int j = 0;

        for (int k = 0; k < nums.length; k++) {
            if (nums[k] % 2 == 0) {
                evens[j] = nums[k];
                j++;
            }
        }
        return evens;
    }

    /** ARRAYLIST: only the even numbers, in order, in a new list. Do you still need to know the size first? */
    static ArrayList<Integer> evensList(int[] nums) {
        ArrayList<Integer> results = new ArrayList<>();
        
        for (int i = 0; i < nums.length;i++) {
            if (nums[i] % 2 == 0) {
                results.add(nums[i]);
            }
        }
        return results;
    }

    /**
     * ARRAYLIST: remove the first element equal to value from this same list. Do nothing if it isn't there.
     * Watch out: list.remove(5) removes whatever is at INDEX 5. list.remove(Integer.valueOf(5)) removes the VALUE 5.
     */
    static void removeValue(ArrayList<Integer> nums, int value) {
        nums.remove(Integer.valueOf(value));
    }

    /** Copy a list into a fixed-size array: [1, 2, 3] -> {1,2,3}. Use a loop. How big must the array be? */
    static int[] toArray(ArrayList<Integer> nums) {
        int[] result = new int[nums.size()];

        for (int i = 0; i<nums.size();i++) {
            result[i] = nums.get(i);
        }
        return result;
    }


    public static void main(String[] args) {
        // Asserts are OFF unless you run with -ea. This stops you thinking tests passed when none ran.
        boolean on = false;
        assert on = true;
        if (!on) throw new IllegalStateException("Asserts are off. Run: java -ea exercises/Ex05Arrays.java");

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

        // DATA max [2 tests]: new int[] {4, 9, 2} -> 9
        // TEST max: put the largest value somewhere other than first or last.
        // TEST max: all negative numbers. What starting value for "biggest so far" would fail this?
        int [] nums = {4,9,2};

        int test1 = max(nums);
        assert test1 == 9 : "Expected 9 got " + test1;
        int [] nums2 = {-1,-5,-9};
        int test2 = max(nums2);
        assert test2 == -1 : "Expected -1 got " + test2;
        
        // DATA reversed [3 tests]: new int[] {1, 2, 3} -> new int[] {3, 2, 1}
        // TEST reversed: compare whole arrays with Arrays.equals. What does == compare instead?
        // TEST reversed: the comment says not to change the original. Make an array, call reversed, then assert on the ORIGINAL.
        // TEST reversed: an even and an odd length, and an empty array.
        
        int[] nums3 = {1,2,3};
        
        int[] nums4 = reversed(nums3);
        assert Arrays.equals(new int[] {3,2,1}, nums4) : "Expected [3,2,1] got " + Arrays.toString(nums4);

        // DATA indexOf [2 tests]: (new int[] {5, 7, 9}, 7) -> 1
        // TEST indexOf: a target that appears twice. Which index should win?
        // TEST indexOf: a target that isn't there.
        
        int test4 = indexOf(new int[] {5,7,9}, 7);
        assert test4 == 1 : "Expected 1, got " + test4;
        
        int test5 = indexOf(new int[] {5, 5, 9}, 5);
        assert test5 == 0 : "Expected 0, got " + test5;

         
        int test6 = indexOf(new int[] {5, 5, 9}, 10);
        assert test6 == -1 : "Expected 0, got " + test6;


        // DATA rotateLeft [3 tests]: (new int[] {1, 2, 3, 4, 5}, 2) -> new int[] {3, 4, 5, 1, 2}
        // TEST rotateLeft: a normal rotation.
        // TEST rotateLeft: k bigger than the length, and k equal to the length.
        int[] nums7 = {1,2,3,4,5};
        int[] test7 = rotateLeft(nums7, 2);
        assert Arrays.equals(new int[] {3,4,5,1,2}, test7) : "Expected [3,4,5,1,2] got " + Arrays.toString(test7);
        
        int[] test8 = rotateLeft(nums7, 6);
        assert Arrays.equals(new int[] {2,3,4,5,1}, test8) : "Expected [2,3,4,5,1] got " + Arrays.toString(test8);

        int[] test9 = rotateLeft(nums7, 5);
        assert Arrays.equals(new int[] {1,2,3,4,5}, test9) : "Expected [1,2,3,4,5] got " + Arrays.toString(test9);

        // DATA prefixSums [2 tests]: new int[] {1, 2, 3, 4} -> new int[] {1, 3, 6, 10}
        // TEST prefixSums: a few numbers, with the totals worked out by hand.
        // TEST prefixSums: an empty array.
        int[] nums10 = {1,2,3,4};
        int[] test10 = prefixSums(nums10);

        assert Arrays.equals(new int[] {1,3,6,10}, test10) : "Expected [1,3,6,10] got " + Arrays.toString(test10);
       

        
        int[] nums11 = {2,4,6,8};
        int[] test11 = prefixSums(nums11);

        assert Arrays.equals(new int[] {2,6,12,20}, test11) : "Expected [2,6,12,20] got " + Arrays.toString(test11);

        // DATA transpose [1 test]: new int[][] {{1, 2}, {3, 4}} -> new int[][] {{1, 3}, {2, 4}}
        // TEST transpose: use a grid that is NOT square. What bug could a square grid hide?
        int[][] nums12 = {{1,2,3}, {4,5,6}};
        
        int[][] nums13 = transpose(nums12);
        assert Arrays.deepEquals(new int[][] {{1,4},{2,5},{3,6}}, nums13) : "Expected grid [1,2,3],[4,5,6] got " + Arrays.deepToString(nums13);
        
 
        int[][] nums14 = {{1,2,3,4}, {5,6,7,8}};
        
        int[][] nums15 = transpose(nums14);
        assert Arrays.deepEquals(new int[][] {{1,5},{2,6},{3,7},{4,8}}, nums15) : "Expected grid [1,5],[2,6],[3,7],[4] " + Arrays.deepToString(nums15);


        // Part 2: fixed size vs ArrayList. Make a list to test with like this:
        //   ArrayList<Integer> list = new ArrayList<>(List.of(1, 2));
        // List.of(...) on its own can't grow or shrink, but it's handy for expected values: list.equals(List.of(1, 2, 3))

        // DATA appendArray [3 tests]: (new int[] {1, 2}, 3) -> new int[] {1, 2, 3}
        // TEST appendArray: a normal append, and appending to an empty array.
        // TEST appendArray: assert on the ORIGINAL array's length afterwards. Could it ever have changed?
        //    96     /** ARRAY: a NEW array, one longer, with value at the end: ({1,2}, 3) -> {1,2,3}. Don't change the original. */
        
        int[] nums16 = {1,2};

        int[] test16 = appendArray(nums16, 3);

        assert Arrays.equals(new int[] {1,2,3}, test16) : "Expected [1,2,3], got " + test16;

        int[] nums17 = {};
        int[] test17 = appendArray(nums17, 5);
        assert Arrays.equals(new int[] {5}, test17) : "Expected [5], got " + Arrays.toString(test17);

        assert nums16.length == 2 : "Expected length of 1, got " + Arrays.toString(test16);
        // DATA appendList [2 tests]: start with [1, 2], append 3 -> the same list is now [1, 2, 3]
        // TEST appendList: assert on the list you passed in. How is this different from your appendArray test?
        // TEST appendList: start empty and append several times. What does size() say?
        
        ArrayList<Integer> list = new ArrayList<>(List.of(1,2));
        appendList(list,3);
        assert list.equals(List.of(1,2,3)) : "Got " + list;

        // DATA evensArray [2 tests]: new int[] {1, 2, 3, 4} -> new int[] {2, 4}
        // TEST evensArray: a mix of odd and even. Would your test notice leftover 0s at the end?
        // TEST evensArray: no even numbers at all. How long should the result be?
        int[] nums21 = {2,4,6,9,11,13};
        
        int[] test20 = evensArray(nums21);
        assert Arrays.equals(new int[] {2,4,6}, test20) : "Expected [2,4,6] got " + test20;

        
        int[] nums22 = {1,3,5,9,11,13};
        
        int[] test21 = evensArray(nums22);
        assert Arrays.equals(new int[] {}, test21) : "Expected [] got " + test20;



        // DATA evensList [2 tests]: new int[] {1, 2, 3, 4} -> [2, 4]
        // TEST evensList: use the same two inputs as evensArray. Which method was easier to write, and why?
        int[] nums23 = {1,2,3,4};

        ArrayList<Integer> results = evensList(nums23);

        assert results.equals(List.of(2,4)) : "Expected [2,4], got " + results;


        int[] nums24 = {1,3,9,13,23};

        ArrayList<Integer> results2 = evensList(nums24);

        assert results2.equals(List.of()) : "Expected [], got " + results2;
        
        // DATA removeValue [3 tests]: start with [5, 6, 7], remove 6 -> the same list is now [5, 7]
        // TEST removeValue: a value that appears twice. How many should be left?
        // TEST removeValue: a list like [1, 2, 3], removing 1. Removing by index by mistake gives a different list. Which one?
        // TEST removeValue: a value that isn't there.
        /**
  147      * ARRAYLIST: remove the first element equal to value from this same list. Do nothing if it isn't there.
  148      * Watch out: list.remove(5) removes whatever is at INDEX 5. list.remove(Integer.valueOf(5)) removes the VALUE 5.
  149      */
        
        ArrayList<Integer> values3 = new ArrayList<>(List.of(1,2,3,4,5,4,5));
        removeValue(values3, 5);
        assert values3.equals(List.of(1,2,3,4,4,5)) : "Expected 1,2,3,4,4,5, got " + values3;
        

        ArrayList<Integer> values4 = new ArrayList<>(List.of(1,2,3));
        removeValue(values4, 1);
        assert values4.equals(List.of(2,3)) : "Expected 1,2,3 got " + values4;
        

        ArrayList<Integer> values5 = new ArrayList<>(List.of(1,2,3,4));
        removeValue(values5, 5);
        assert values5.equals(List.of(1,2,3,4)) : "Expected 1,2,3,4 got " + values5;
        // DATA toArray [2 tests]: [1, 2, 3] -> new int[] {1, 2, 3}
        // TEST toArray: a list with a few numbers, and an empty list.
        //   154     /** Copy a list into a fixed-size array: [1, 2, 3] -> {1,2,3}. Use a loop. How big must the array be? */
        ArrayList<Integer> values20 = new ArrayList<>(List.of(1,2,3));
        int[] results30 = toArray(values20);
        assert Arrays.equals(new int[] {1,2,3}, results30) : "Expected [1,2,3], got " + results30;
        
        
        ArrayList<Integer> values21 = new ArrayList<>(List.of());
        int[] results31 = toArray(values21);
        assert Arrays.equals(new int[] {}, results31) : "Expected [], got " + results31;
        System.out.println("Ex05Arrays: no assert failed.");
    }
}

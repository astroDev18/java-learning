import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

/*
 * Exercise 14: Interview tools
 *
 * DO THIS AFTER Ex09 (Collections) and Ex06 (Recursion).
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Write your tests in main (hints are there), then run:  java -ea exercises/Ex14InterviewTools.java
 *
 * Topics: Comparator, PriorityQueue (heap), ArrayDeque as a queue, linked list nodes, tree nodes, BFS
 *
 *   PriorityQueue<Integer> heap = new PriorityQueue<>();                            smallest comes out first
 *   PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.reverseOrder());   largest comes out first
 *   heap.add(5)   heap.peek() (look)   heap.poll() (remove)   heap.size()
 *
 *   Queue<Integer> queue = new ArrayDeque<>();
 *   queue.add(5) (joins the back)   queue.poll() (leaves the front)   queue.isEmpty()
 */
public class Ex14InterviewTools {

    // ---------- Part 1: sorting and heaps ----------

    /**
     * A NEW list sorted by length, shortest first. Same length: alphabetical. Don't change the original.
     * ["pear", "fig", "kiwi", "apple"] -> ["fig", "kiwi", "pear", "apple"]
     * Hint: copy the list, then copy.sort((a, b) -> ...). Integer.compare(x, y) and a.compareTo(b) both return an int.
     */
    static List<String> sortByLength(List<String> words) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * The k largest numbers, largest first: ({5, 1, 9, 3, 7}, 2) -> [9, 7]. You can assume 1 <= k <= nums.length.
     * Use a heap that never holds more than k numbers. Which end should fall out when it gets too big?
     */
    static List<Integer> topK(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Join intervals that overlap or touch: {{1,3},{2,6},{8,10}} -> {{1,6},{8,10}}. The input can be in any order.
     * Hint: sort by start first. Then compare each interval with the LAST one in your result.
     * Turning a List<int[]> into an int[][]: list.toArray(new int[0][])
     */
    static int[][] mergeIntervals(int[][] intervals) {
        throw new UnsupportedOperationException("TODO");
    }

    // ---------- Part 2: linked lists ----------

    /** One link in a chain. The last node's next is null. An empty list is just null. */
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    /** Test helper, already done: chain(1, 2, 3) builds 1 -> 2 -> 3 and returns the first node. */
    static ListNode chain(int... vals) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int v : vals) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    /** Walk the chain and copy the values into a list: 1 -> 2 -> 3 gives [1, 2, 3]. You'll use this in your tests. */
    static List<Integer> values(ListNode head) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Reverse the chain by changing the next pointers, and return the new first node.
     * Hint: three variables: prev, curr and next. Draw it on paper first.
     */
    static ListNode reverseList(ListNode head) {
        throw new UnsupportedOperationException("TODO");
    }

    /** True if the chain loops back on itself. Hint: one pointer moves 1 step, the other moves 2. What happens in a loop? */
    static boolean hasCycle(ListNode head) {
        throw new UnsupportedOperationException("TODO");
    }

    // ---------- Part 3: trees and BFS ----------

    /** A tree node with up to two children. A missing child is null. An empty tree is just null. */
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    /** How many levels the tree has. An empty tree has 0. Use recursion. */
    static int maxDepth(TreeNode root) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * The values level by level, left to right. For 3 with children 9 and 20: [[3], [9, 20]]
     * Use a queue. Hint: queue.size() at the start of a round tells you how many nodes are on this level.
     */
    static List<List<Integer>> levelOrder(TreeNode root) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Fewest steps from the top-left cell to the bottom-right one, or -1 if you can't get there.
     * 0 is open and 1 is a wall. Move up, down, left or right. You can assume the start is open.
     * {{0,0},{1,0}} -> 2. Use BFS: a queue of cells, plus a record of which cells you've already visited.
     */
    static int shortestPath(int[][] grid) {
        throw new UnsupportedOperationException("TODO");
    }

    public static void main(String[] args) {
        // Asserts are OFF unless you run with -ea. This stops you thinking tests passed when none ran.
        boolean on = false;
        assert on = true;
        if (!on) throw new IllegalStateException("Asserts are off. Run: java -ea exercises/Ex14InterviewTools.java");

        // Work out the expected answer yourself from the method's comment, not by running your code.
        // Each "DATA" line shows normal input -> output, and how many tests you owe that method.
        // Reminder: .equals for text and lists, Arrays.deepEquals for int[][], == for int and boolean.

        // DATA sortByLength [2 tests]: List.of("pear", "fig", "apple") -> List.of("fig", "pear", "apple")
        // TEST sortByLength: two words of the same length, given in the wrong order.
        // TEST sortByLength: the comment says not to change the original. Prove it.

        // DATA topK [3 tests]: (new int[] {5, 1, 9, 3, 7}, 2) -> List.of(9, 7)
        // TEST topK: a normal case, and one with duplicates among the largest.
        // TEST topK: k equal to the length. What does the result look like?

        // DATA mergeIntervals [4 tests]: new int[][] {{1, 3}, {2, 6}, {8, 10}} -> new int[][] {{1, 6}, {8, 10}}
        // TEST mergeIntervals: input that is out of order, and two intervals that only touch, like {1,4} and {4,5}.
        // TEST mergeIntervals: one interval completely inside another. Which end should win?
        // TEST mergeIntervals: nothing overlaps.

        // DATA values [2 tests]: chain(1, 2, 3) -> List.of(1, 2, 3)
        // TEST values: a normal chain, and an empty one (null).

        // DATA reverseList [3 tests]: values(reverseList(chain(1, 2, 3))) -> List.of(3, 2, 1)
        // TEST reverseList: several nodes, a single node, and an empty chain.

        // DATA hasCycle [3 tests]: chain(1, 2, 3) -> false
        // TEST hasCycle: no loop, and null.
        // TEST hasCycle: make a loop yourself: ListNode a = chain(1, 2, 3); a.next.next.next = a;

        // DATA maxDepth [3 tests]: new TreeNode(3, new TreeNode(9), new TreeNode(20)) -> 2
        // TEST maxDepth: an empty tree and a single node.
        // TEST maxDepth: a lopsided tree, where one side is deeper.

        // DATA levelOrder [2 tests]: new TreeNode(3, new TreeNode(9), new TreeNode(20)) -> List.of(List.of(3), List.of(9, 20))
        // TEST levelOrder: a tree with three levels and a missing child somewhere.
        // TEST levelOrder: an empty tree.

        // DATA shortestPath [4 tests]: new int[][] {{0, 0}, {1, 0}} -> 2
        // TEST shortestPath: a grid where a wall forces a detour. Count the steps by hand.
        // TEST shortestPath: a blocked grid, a 1x1 grid, and a grid that is NOT square.

        System.out.println("Ex14InterviewTools: no assert failed.");
    }
}

/*
 * LeetCode 26 · Remove Duplicates from Sorted Array · Easy
 * Done on: Fri 11 Dec 2026
 * https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 *
 * Question: the array is sorted. Remove duplicates IN PLACE so each value appears once,
 * and return k = the number of unique values. The first k slots must hold them in order.
 * Examples: [1,1,2] -> 2 ([1,2]), [0,0,1,1,1,2,2,3,3,4] -> 5 ([0,1,2,3,4])
 *
 * Approach (write index, like Move Zeroes): sorted means duplicates sit next to each other,
 * so nums[i] is new exactly when nums[i] != nums[i-1]. The first element is always kept,
 * so the write index m starts at 1 and the loop starts at i = 1.
 * Why comparing with nums[i-1] is safe even though we overwrite: m <= i always, and the only
 * write that can touch index i-1 copies nums[i-1] onto itself.
 * (The other common form compares with the last written value: nums[i] != nums[m-1].)
 * Time O(n), Space O(1).
 *
 * My notes: wrote it myself, using the Move Zeroes pattern. Small fixes: missing ; after m++,
 * missing } for the loop, unused variable p. Empty array would return 1 (LeetCode guarantees
 * n >= 1; guard with if (n == 0) return 0).
 */
import java.util.Arrays;

public class LC0026_RemoveDuplicates {

    static class Solution {
        public int removeDuplicates(int[] nums) {
            int n = nums.length;
            if (n == 0) return 0;
            int m = 1;
            for (int i = 1; i < n; i++) {
                if (nums[i] != nums[i - 1]) {
                    nums[m] = nums[i];
                    m++;
                }
            }
            return m;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] tests = {{1, 1, 2}, {0, 0, 1, 1, 1, 2, 2, 3, 3, 4}, {5}, {1, 2, 3}, {2, 2, 2}};
        for (int[] t : tests) {
            int k = s.removeDuplicates(t);
            System.out.println(k + " " + Arrays.toString(Arrays.copyOf(t, k)));
        }
    }
}

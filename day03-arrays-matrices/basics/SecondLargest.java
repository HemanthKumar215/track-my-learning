/*
 * Day 3 · Basic · Second Largest Element
 * Done on: Thu 19 Nov – Fri 11 Dec 2026
 *
 * Question: return the second largest DISTINCT value, or -1 if it does not exist.
 * Examples: [12, 35, 1, 10, 34, 35] -> 34, [10, 5, 10] -> 5, [7, 7, 7] -> -1
 *
 * Solution 1 (sort): sort, then scan from the end for the first value != max. O(n log n).
 * Solution 2 (two passes, my approach): pass 1 finds largest; pass 2 finds the biggest value
 *   that is strictly less than largest (skips every copy of the max -> handles duplicates).
 *   second starts at -1, so if nothing qualifies ([7, 7, 7]) the answer is -1.
 *   O(n) time, O(1) space. (-1 as the start assumes non-negative values; otherwise use
 *   Integer.MIN_VALUE and convert at the end.)
 * Solution 3 (one pass): when x > first: second = first, first = x;
 *   else if x < first && x > second: second = x.
 * Same pattern as the MSC "backup route" question (best and second best).
 *
 * My mistakes (fixed):
 *   - suggested starting second at 7 (the max) -> [7,7,7] would return 7
 *   - arr.size -> arr.length (array: length, String: length(), ArrayList: size())
 *   - `if arr[i] > largest;` -> needs ( ) and NO semicolon (an empty if makes the next
 *     line run every time, so largest becomes the LAST element)
 *   - `for (int i = i < n; ...)` -> missing `0;`
 */
public class SecondLargest {

    static int secondLargest(int[] arr) {
        int n = arr.length;
        int largest = arr[0];
        int second = -1;
        for (int i = 0; i < n; i++) {               // pass 1
            if (arr[i] > largest)
                largest = arr[i];
        }
        for (int i = 0; i < n; i++) {               // pass 2
            if (arr[i] > second && arr[i] < largest) {
                second = arr[i];
            }
        }
        return second;
    }

    static int secondLargestOnePass(int[] arr) {
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int x : arr) {
            if (x > first) { second = first; first = x; }
            else if (x < first && x > second) second = x;
        }
        return second == Integer.MIN_VALUE ? -1 : second;
    }

    public static void main(String[] args) {
        int[][] tests = {{12, 35, 1, 10, 34, 35}, {10, 5, 10}, {7, 7, 7}, {1, 2}, {5}};
        for (int[] t : tests)
            System.out.println(secondLargest(t) + " " + secondLargestOnePass(t));   // 34 5 -1 1 -1
    }
}

package src.algorithms;

public class ArrayOps {

    /** Return minimum value in array. Assumes nums.length > 0. */
    public static int min(int[] nums) {
        int m = nums[0];
        for (int n : nums) if (n < m) m = n;
        return m;
    }

    /** Return maximum value in array. Assumes nums.length > 0. */
    public static int max(int[] nums) {
        int m = nums[0];
        for (int n : nums) if (n > m) m = n;
        return m;
    }

    /** Return sum (fits in int for small inputs; OK for demo). */
    public static int sum(int[] nums) {
        int s = 0;
        for (int n : nums) s += n;
        return s;
    }

    /** In-place bubble sort (ascending). Returns the same array for convenience. */
    public static int[] bubbleSort(int[] nums) {
        boolean swapped = true;
        int n = nums.length;
        while (swapped) {
            swapped = false;
            for (int i = 1; i < n; i++) {
                if (nums[i - 1] > nums[i]) {
                    int tmp = nums[i - 1];
                    nums[i - 1] = nums[i];
                    nums[i] = tmp;
                    swapped = true;
                }
            }
            n--; // last element is in place
        }
        return nums;
    }

    /** Linear search: returns index if found, -1 otherwise. */
    public static int linearSearch(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) return i;
        }
        return -1;
    }

    /** Helper: join array as space-separated string. */
    public static String join(int[] nums) {
        if (nums == null || nums.length == 0) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nums.length; i++) {
            if (i > 0) sb.append(' ');
            sb.append(nums[i]);
        }
        return sb.toString();
    }
}

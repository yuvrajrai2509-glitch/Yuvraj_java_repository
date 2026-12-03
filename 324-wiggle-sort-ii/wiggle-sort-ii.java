import java.util.Arrays;

class Solution {
    public void wiggleSort(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int idx = n - 1;

        // Fill odd indices with the largest elements
        for (int i = 1; i < n; i += 2) {
            nums[i] = sorted[idx--];
        }

        // Fill even indices with the remaining smaller elements
        for (int i = 0; i < n; i += 2) {
            nums[i] = sorted[idx--];
        }
    }
}

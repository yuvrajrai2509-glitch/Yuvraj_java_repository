class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] count = new int[101];
        int[] result = new int[nums.length];

        // 1. Count the frequency of each number
        for (int num : nums) {
            count[num]++;
        }

        // 2. Compute prefix sums: count[i] now stores how many numbers are <= i
        for (int i = 1; i <= 100; i++) {
            count[i] += count[i - 1];
        }

        // 3. For each number, the count of smaller numbers is count[num - 1]
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                result[i] = 0;
            } else {
                result[i] = count[nums[i] - 1];
            }
        }

        return result;
    }
}

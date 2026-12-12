import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long limit = 100000L;

        long p1 = Math.abs((long) nums[n - 1] * nums[n - 2]);
        long p2 = Math.abs((long) nums[0] * nums[1]);
        long p3 = Math.abs((long) nums[0] * nums[n - 1]);

        long maxPairProduct = Math.max(p1, Math.max(p2, p3));

        return maxPairProduct * limit;
    }
}

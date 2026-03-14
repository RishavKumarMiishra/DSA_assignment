public class SlidingWindow {
    public static void main(String[] ar) {

    }

    public int largestSubArray(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            if (i >= k - 1) {
                ans = Math.max(ans, sum);
                sum -= nums[i - k + 1];
            }
        }
        return ans;
    }
}

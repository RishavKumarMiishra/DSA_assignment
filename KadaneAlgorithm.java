public class KadaneAlgorithm {
    public static void main(String[] args) {
        int[] arr = new int[]{-5, 4};
        KadaneAlgorithm kadaneAlgorithm = new KadaneAlgorithm();
        System.out.println(kadaneAlgorithm.largestSum(arr));
    }
    public int largestSum(int[] nums) {
        int n = nums.length;
        int i = 0;
        int j = 0;
        int sum = 0;
        int ans = Integer.MIN_VALUE;
        while (j < n) {
            sum += nums[j];
            if (sum > ans) ans = sum;
            j++;
            while (i < j && sum < 0) {
                sum -= nums[i];
                i++;
            }

        }
        return ans;
    }
}

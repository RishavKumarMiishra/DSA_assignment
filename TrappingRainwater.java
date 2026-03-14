public class TrappingRainwater {
    public static void main(String[] args) {

    }

    public int trapWater(int[] arr) {
        int n = arr.length;
        int[] postMax = new int[n];
        int max = 0;
        for (int i = n-1; i >= 0; i--) {
            postMax[i] = max;
            max = Math.max(max, arr[i]);
        }
        max = 0;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans += Math.min(max, postMax[i]);
            max = Math.max(arr[i], max);
        }

        return ans;
    }
}

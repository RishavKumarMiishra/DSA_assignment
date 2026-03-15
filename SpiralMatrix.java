import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {
    public static void mains(String[] a) {

    }

    public List<Integer> makeSpiral(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int i = 0;
        int j = n - 1;
        int k = 0;
        int l = m - 1;
        List<Integer> ans = new ArrayList<>();
        while (i <= j && k <= l) {

            for (int col = k; col <= l; col++) {
                ans.add(matrix[i][col]);
            }
            i++;

            for (int row = i; row <= j; row++) {
                ans.add(matrix[row][l]);
            }
            l--;

            if (i <= j) {
                for (int col = l; col >= k; col--) {
                    ans.add(matrix[j][col]);
                }
                j--;
            }

            if (k <= l) {
                for (int row = j; row >= i; row--) {
                    ans.add(matrix[row][k]);
                }
                k++;
            }
        }

        return ans;
    }
}

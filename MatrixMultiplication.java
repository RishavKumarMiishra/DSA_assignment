public class MatrixMultiplication {

    public static void main(String[] args) {

    }

    public int[][] mult(int[][] a, int[][] b) {
        int aRow = a.length;
        int aCol = a[0].length;
        int bRow = b.length;
        int bCol = b[0].length;

        if (aCol != bRow) return new int[][]{};
        int[][] ans = new int[aRow][bCol];
        for (int i = 0; i < aRow; i++) {
            for (int j = 0; j < bCol; j++) {
                int sum = 0;
                for (int k = 0; k < aCol; k++) {
                    sum += a[i][k] * b[k][j];
                }
                ans[i][j] = sum;
            }
        }
        return ans;
    }
}

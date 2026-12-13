
public class MatrixMultiplication {
    public static void main(String[] args) {

        int[][] a = {
            {1, 2},
            {3, 4}
        };

        int[][] b = {
            {5, 6},
            {7, 8}
        };

        int r1 = a.length;
        int c1 = a[0].length;

        int r2 = b.length;
        int c2 = b[0].length;

        if (c1 != r2) {
            System.out.println("Multiplication not possible");
            return;
        }

        int[][] c = new int[r1][c2];

        for (int i = 0; i < r1; i++) {

            for (int j = 0; j < c2; j++) {

                for (int k = 0; k < c1; k++) {

                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        for (int i = 0; i < r1; i++) {

            for (int j = 0; j < c2; j++) {
                System.out.print(c[i][j] + " ");
            }

            System.out.println();
        }
    }
}

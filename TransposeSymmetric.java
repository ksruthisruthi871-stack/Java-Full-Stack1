
public class TransposeSymmetric {
    public static void main(String[] args) {

        int[][] a = {
            {1, 2},
            {2, 1}
        };

        int rows = a.length;
        int cols = a[0].length;

        int[][] transpose = new int[cols][rows];

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {

                transpose[j][i] = a[i][j];
            }
        }

        System.out.println("Transpose:");

        for (int i = 0; i < cols; i++) {

            for (int j = 0; j < rows; j++) {
                System.out.print(transpose[i][j] + " ");
            }

            System.out.println();
        }

        boolean symmetric = true;

        if (rows != cols) {
            symmetric = false;
        } else {

            for (int i = 0; i < rows; i++) {

                for (int j = 0; j < cols; j++) {

                    if (a[i][j] != a[j][i]) {
                        symmetric = false;
                        break;
                    }
                }

                if (!symmetric) {
                    break;
                }
            }
        }

        if (symmetric) {
            System.out.println("Symmetric: Yes");
        } else {
            System.out.println("Symmetric: No");
        }
    }
}

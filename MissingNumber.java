
public class MissingNumber {
    public static void main(String[] args) {

        int[] a = {1, 2, 4, 5};

        int n = 5;

        long expected = (long) n * (n + 1) / 2;

        long actual = 0;

        for (int i = 0; i < a.length; i++) {
            actual = actual + a[i];
        }

        long missing = expected - actual;

        System.out.println(missing);
    }
}

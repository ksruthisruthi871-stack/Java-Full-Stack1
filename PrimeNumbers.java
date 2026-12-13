public class PrimeNumbers {
    public static void main(String[] args) {

        int start = 10;
        int end = 30;

        for (int i = start; i <= end; i++) {

            boolean prime = true;

            if (i < 2) {
                prime = false;
            }

            for (int j = 2; j * j <= i; j++) {

                if (i % j == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime) {
                System.out.print(i + " ");
            }
        }
    }
}

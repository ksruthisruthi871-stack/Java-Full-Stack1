
public class SubarraySum {
    public static void main(String[] args) {

        int[] a = {1, 2, 3, 7, 5};
        int target = 12;

        int start = 0;
        int sum = 0;
        boolean found = false;

        for (int end = 0; end < a.length; end++) {

            sum = sum + a[end];

            while (sum > target && start <= end) {
                sum = sum - a[start];
                start++;
            }

            if (sum == target) {

                for (int i = start; i <= end; i++) {
                    System.out.print(a[i] + " ");
                }

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Subarray not found");
        }
    }
}

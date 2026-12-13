
public class MajorityElement {
    public static void main(String[] args) {

        int[] a = {3, 3, 4, 2, 3, 3, 3};

        int candidate = 0;
        int count = 0;

        // Step 1: Find candidate
        for (int i = 0; i < a.length; i++) {

            if (count == 0) {
                candidate = a[i];
            }

            if (a[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }

        // Step 2: Verify candidate
        count = 0;

        for (int i = 0; i < a.length; i++) {

            if (a[i] == candidate) {
                count++;
            }
        }

        if (count > a.length / 2) {
            System.out.println(candidate);
        } else {
            System.out.println("No Majority Element");
        }
    }
}

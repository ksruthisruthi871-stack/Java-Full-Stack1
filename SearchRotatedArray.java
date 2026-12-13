
public class SearchRotatedArray {
    public static void main(String[] args) {

        int[] a = {4, 5, 6, 7, 0, 1, 2};

        int target = 0;

        int low = 0;
        int high = a.length - 1;

        int result = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (a[mid] == target) {
                result = mid;
                break;
            }

            // Check left half
            if (a[low] <= a[mid]) {

                if (target >= a[low] &&
                    target < a[mid]) {

                    high = mid - 1;

                } else {

                    low = mid + 1;
                }
            }

            // Check right half
            else {

                if (target > a[mid] &&
                    target <= a[high]) {

                    low = mid + 1;

                } else {

                    high = mid - 1;
                }
            }
        }

        System.out.println(result);
    }
}

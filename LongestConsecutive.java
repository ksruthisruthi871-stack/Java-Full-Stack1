
import java.util.HashSet;

public class LongestConsecutive {
    public static void main(String[] args) {

        int[] a = {100, 4, 200, 1, 3, 2};

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < a.length; i++) {
            set.add(a[i]);
        }

        int max = 0;

        for (int i = 0; i < a.length; i++) {

            if (!set.contains(a[i] - 1)) {

                int count = 1;
                int num = a[i];

                while (set.contains(num + 1)) {
                    num++;
                    count++;
                }

                max = Math.max(max, count);
            }
        }

        System.out.println(max);
    }
}

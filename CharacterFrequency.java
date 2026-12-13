
public class CharacterFrequency {
    public static void main(String[] args) {

        String s = "banana";

        for (int i = 0; i < s.length(); i++) {

            boolean visited = false;

            for (int j = 0; j < i; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    visited = true;
                    break;
                }
            }

            if (!visited) {

                int count = 0;

                for (int j = 0; j < s.length(); j++) {
                    if (s.charAt(i) == s.charAt(j)) {
                        count++;
                    }
                }

                System.out.println(s.charAt(i) + " = " + count);
            }
        }
    }
}

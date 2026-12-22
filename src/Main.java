public class Main {
    public static void main(String[] args) {
        String input = "J@va the be$t!123";
        System.out.println("Input: " + input);
        System.out.println("Output: " + reverseOnlyLetters(input));
    }

    public static String
    reverseOnlyLetters(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }
        char[] chars = s.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            while (left < right && !
                    Character.isLetter(chars[left])) {
                left++;
            }
            while (left < right && !
                    Character.isLetter(chars[right])) {
                right--;
            }
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }
            return new String(chars); // finall
        }
    }
    // end of solution

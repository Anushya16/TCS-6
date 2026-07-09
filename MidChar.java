import java.util.*;

public class MidChar {
    public static void main(String[] args) {
        String str = "abcabcade";
        char oldChar = 'a';
        char newChar = 'z';

        int[] pos = new int[str.length()];
        int count = 0;

        // Store positions of the character
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == oldChar) {
                pos[count++] = i;
            }
        }

        if (count > 0) {
            int index;

            if (count % 2 == 0)
                index = pos[count / 2];      // Right-middle for even
            else
                index = pos[count / 2];      // Middle for odd

            char[] arr = str.toCharArray();
            arr[index] = newChar;

            System.out.println(new String(arr));
        } else {
            System.out.println(str);
        }
    }
}
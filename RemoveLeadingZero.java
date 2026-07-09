import java.util.*;

public class RemoveLeadingZero {
    public static void main(String[] args) {
        String str = "000012035609800";

        int i = 0;

        while (i < str.length() && str.charAt(i) == '0') {
            i++;
        }

        System.out.println(str.substring(i));
    }
}
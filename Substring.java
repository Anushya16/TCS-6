import java.util.*;

public class Substring {
    public static void main(String[] args) {
        String str = "hello world";
        String oldWord = "world";
        String newWord = "all";

        String result = str.replace(oldWord, newWord);

        System.out.println(result);
    }
}
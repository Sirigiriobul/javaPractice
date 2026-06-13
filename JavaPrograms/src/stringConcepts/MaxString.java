package stringConcepts;

public class MaxString {

    public static void main(String[] args) {
        String abc = "I am Automation Test Engineer";
        String[] arr = abc.split(" ");
        String max = arr[0];
        for (String maxString : arr) {
            if (maxString.length() > max.length()) {
                max = maxString;
            }
        }
        System.out.println("Maximum length string is: " + max);
    }
}
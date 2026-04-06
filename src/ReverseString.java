public class ReverseString {

    // переворот строки
    public static String reverse(String s) {
        if (s.isEmpty()) return s;

        return reverse(s.substring(1)) + s.charAt(0);
    }

    public static void main(String[] args) {
        String text = "hello";

        String result = reverse(text);

        System.out.println("Reversed: " + result);
    }
}
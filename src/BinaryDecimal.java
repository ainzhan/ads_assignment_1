public class BinaryDecimal {


    public static int bin2dec(String s) {
        if (s.length() == 0) return 0;

        int lastDigit = s.charAt(s.length() - 1) - '0';

        return bin2dec(s.substring(0, s.length() - 1)) * 2 + lastDigit;
    }

    public static void main(String[] args) {
        String binary = "1010";

        int result = bin2dec(binary);

        System.out.println("Decimal: " + result);
    }
}
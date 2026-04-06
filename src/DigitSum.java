public class DigitSum {

    // сумма цифр
    public static int sum(int n) {
        if (n == 0) return 0;

        return n % 10 + sum(n / 10);
    }

    public static void main(String[] args) {
        int n = 123;

        int result = sum(n);

        System.out.println("Sum of digits: " + result);
    }
}
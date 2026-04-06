public class ReverseInteger {

    // метод для переворота числа
    public static void printReversal(int n) {
        if (n == 0) return;

        System.out.print(n % 10); // берём последнюю цифру
        printReversal(n / 10);    // убираем последнюю цифру
    }

    public static void main(String[] args) {
        int n = 123;

        printReversal(n); // вывод: 321
    }
}
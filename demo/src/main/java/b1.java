import java.util.Scanner;

public class b1 {
    static  void tinhtong(int a, int b) {
        int tong = a + b;
        System.out.println("Tổng 2 số là: " + tong);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character
        int b = scanner.nextInt();
        tinhtong(a, b);
    }
}

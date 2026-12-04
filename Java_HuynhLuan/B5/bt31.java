package B5;

import java.util.Scanner;

public class bt31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Moi ban nhap vao gia tri cua n: ");
        n = sc.nextInt();

        int tong = 0;
        for (int i = 0; i <= n; i++) {
            if (i % 2 == 0) {
                // so chan
                tong = tong - i;
            }
            else{
                // so le
                tong = tong + i;
            }

        }

        System.out.println("ket qua la: " + tong);
    }
}

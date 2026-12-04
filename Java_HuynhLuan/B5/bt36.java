package B5;

import java.util.Scanner;

public class bt36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Moi ban nhap vao gia tri cua n: ");
        n = sc.nextInt();
        long ketqua = 0;
        for (int j = 1; j <= n; j++) { // n=4 | j lần lượt 1,2,3,4
            int tong = 1;
            for (int i = 1; i <= j; i++) {
                tong = tong * i;
            }
            ketqua = ketqua + tong;
        }
        System.out.println("ket qua la: " + ketqua);
    }
}

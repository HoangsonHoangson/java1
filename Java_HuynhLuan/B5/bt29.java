package B5;

import java.util.Scanner;

public class bt29 {
    // Tổng các số từ 1->n

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Moi ban nhap vao gia tri cua n: ");
        n = sc.nextInt();

        int tong = 0;
        for(int i=0; i<=n; i++){
            tong = tong + i;
        }

        System.out.println("Tong tu 0 den n la: " + tong);
    }
}

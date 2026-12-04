package B5;

import java.util.Scanner;

public class bt30 {
    // Tính tổng các số từ 0->2n+1
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Moi ban nhap vao gia tri cua n: ");
        n = sc.nextInt();

        int tong = 0;
        for(int i=0; i<=n; i++){
            tong = tong + (2*i + 1);
        }

        System.out.println("Tong tu 0 den n la: " + tong);
    }
}

package B5;

import java.util.Scanner;

public class bt32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Moi ban nhap vao gia tri cua n: ");
        n = sc.nextInt();

        int tong = 1;
        for(int i=1; i<=n; i++){
            tong = tong * i;
           
        }

        System.out.println("ket qua la: " + tong);
        // Math.pow(hệ số gốc,tham số mũ)
    }
}

package B6;

import java.util.Scanner;

public class bai48 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.println("Moi ban nhap vao so nguyen duong n: ");
            n = sc.nextInt();
        } while (n < 0);
        // Toi day cac em lay duoc gia tri n chinh xac theo dieu kien cua de bai
        if(cacSoHoanThien(n) !=0){
            System.out.println("Tong so hoan thien trong pham vi tim kiem la: " + cacSoHoanThien(n));
        }
        else{
            System.out.println("Khong tim thay so hoan thien nao");
        }
    }

    // Lay ra tat ca con so tu 0->n
    public static int cacSoHoanThien(int n) {
        int dem = 0;
        for (int i = 1; i <= n; i++) {
            // lan luot kiem tra tung con i xem co phai la so hoan thien khong
            if (laSoHoanThien(i) == true) {
                dem++;
            }
        }
        return dem;
    }

    public static boolean laSoHoanThien(int i) {
        boolean ketQua = false;
        int sum = 0;
        for (int j = 1; j < i; j++) {
            if (i % j == 0) {
                sum = sum + j;
            }
        }
        if (sum == i) {
            ketQua = true;
        }
        return ketQua;
    }
}

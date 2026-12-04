package B4;

import java.util.Scanner;

public class bai27 {
    public static void main(String[] args) {
        // Input: Là một dãy số nguyên dương từ số A đến số B
        // Output: Là các số nguyên tố thuộc khoảng AB

        Scanner sc = new Scanner(System.in);
        System.out.println("Moi ban nhap so nguyen A: ");
        int soNguyenA = sc.nextInt();

        System.out.println("Moi ban nhap so nguyen B: ");
        int soNguyenB = sc.nextInt();

        for (int j = soNguyenA; j <= soNguyenB; j++) {
            boolean laSoNguyenTo = true;

            if (j < 2) {
                // System.out.println("khong phai la so nguyen to");
            } else {
                for (int i = 2; i < j; i++) {
                    if (j % i == 0) {
                        laSoNguyenTo = false;
                        break;
                    }
                }

                if (laSoNguyenTo == true) {
                    System.out.println("So nguyen to: " + j);
                } else {
                    // System.out.println("khong phai la so nguyen to");
                }
            }
        }
    }
}

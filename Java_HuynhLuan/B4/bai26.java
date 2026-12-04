package B4;

import java.util.Scanner;

public class bai26 {
    public static void main(String[] args) {
        // Input: Là một số nguyên dương
        // Output: Số nguyên dương có phải là số nguyên tố không

        Scanner sc = new Scanner(System.in);
        System.out.println("Moi ban nhap so nguyen can kiem tra: ");
        int soNguyen = sc.nextInt();
        boolean laSoNguyenTo = true;

        if (soNguyen < 2) {
            System.out.println("khong phai la so nguyen to");
        } else {
            for (int i = 2; i < soNguyen; i++) {
                if (soNguyen % i == 0) {
                    laSoNguyenTo = false;
                    break;
                }
            }

            if (laSoNguyenTo == true) {
                System.out.println("so ban da nhap la so nguyen to");
            } else {
                System.out.println("khong phai la so nguyen to");
            }
        }
    }
}

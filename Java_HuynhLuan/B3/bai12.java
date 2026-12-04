package B3;

import java.util.Scanner;

public class bai12 {
    public static void main(String[] args) {
        // Input: So nguyen a,b, nguoi dung nhap vao
        // Output: Ket qua lon nhat (a,b)
        // Thuat toan: dung if...else
        int a, b;
        Scanner sc = new Scanner(System.in);
        System.out.println("Moi bac nhap vao so nguyen a: ");
        a = sc.nextInt();

        System.out.println("Moi bac nhap vao so nguyen b: ");
        b = sc.nextInt();

        if (a > b) {
            System.out.println("So lon nhat trong hai so la: " + a);
        } else {
            System.out.println("So lon nhat trong hai so la: " + b);
        }

    }
}

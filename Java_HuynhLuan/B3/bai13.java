package B3;

import java.util.Scanner;

public class bai13 {
    public static void main(String[] args) {
        // Input: a,b,c
        // Thuat toan: if-else
        // Output: Gia tri lon nhat (a,b,c)
        int a, b, c;
        Scanner sc = new Scanner(System.in);
        System.out.println("Moi nhap so nguyen a: ");
        a = sc.nextInt();

        System.out.println("Moi nhap so nguyen b: ");
        b = sc.nextInt();

        System.out.println("Moi nhap so nguyen c: ");
        c = sc.nextInt();

        if (a >= b && a >= c) {
            System.out.println("So lon nhat la: " + a);
        } else if (b >= c && b >= a) {
            System.out.println("So lon nhat la: " + b);
        }
        else{
            System.out.println("So lon nhat la: " + c);
        }
    }
}

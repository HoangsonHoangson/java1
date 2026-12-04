package B2;

import java.util.Scanner;

public class bt7 {
    // Viết chương trình cho phép nhập giờ, phút, giây và chuyển đổi sang giây.
    // Input: Giờ phút giây ( người dùng nhập)
    // Output: In ra giây
    public static void main(String[] args){
        // Nhập từ bàn phím về giờ phút giây  
        Scanner sc = new Scanner(System.in);
        double gio,phut,giay,kq;
        System.out.println("Moi bac nhap vao gio: ");
        gio = sc.nextDouble();
        System.out.println("Moi bac nhap vao phut: ");
        phut = sc.nextDouble();
        System.out.println("Moi bac nhap vao giay");
        giay = sc.nextDouble();

        kq = gio*3600 + phut*60 + giay;

        System.out.println("Ket qua cua bac duoc chuyen doi sang giay la: " + kq);
    }
}

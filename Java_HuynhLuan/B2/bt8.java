package B2;

import java.util.Scanner;

public class bt8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // khai báo hằng số PI
        final double PI = 3.14;
        int giayDauVao;
        int gio,phut,giay;
        System.out.println("Moi bac nhap vao so giay");
        giayDauVao = sc.nextInt();

        gio = giayDauVao/3600;
        giayDauVao = giayDauVao%3600;

        phut = giayDauVao/60;
        giayDauVao = giayDauVao%60;

        giay = giayDauVao;

        System.out.println(gio + " gio " + phut + " phut " + giay + " giay");
            // 5 gio 7 phut 10 giay
    }
}

package B7;

import java.util.Scanner;

public class bai50 {
    public static void main(String[] args) {
        // B1. Nhan gio bat dau va gio ket thuc tu nguoi dung
        // B2. Kiem tra tinh chinh xac cua du lieu nhan vao
        // B3. viet ham kiem tra

        Scanner sc = new Scanner(System.in);

        int gioBD;
        int gioKT;

        System.out.println("Moi ban nhap gio bat dau: ");
        gioBD = sc.nextInt();

        System.out.println("Moi ban nhap gio ket thuc: ");
        gioKT = sc.nextInt();

        do {
            if(gioBD > gioKT || gioBD < 6 || gioKT > 21){
                System.out.println("Ban nhap chua chinh xac, nhap lai thoi gian bat dau: ");
                gioBD = sc.nextInt();

                System.out.println("Ban nhap chua chinh xac, nhap lai thoi gian ket thuc: ");
                gioKT = sc.nextInt();
            }
        } while ((gioBD > gioKT) || gioBD < 0 || gioKT < 0);

        // tham so truyen vao ham: thoi gian bat dau, thoi gian ket thuc.
        double chiPhi = tinhTienNet(gioBD, gioKT);
        System.out.println("Tong chi phi la: " + chiPhi);
    }
    public static double tinhTienNet(int thoiGianBD, int thoiGianKT){
        double chiPhi = 0;
        int gioTruoc17 = 0;
        int gioSau17 = 0;

        if(thoiGianBD <= 17){
            gioTruoc17 = 17 - thoiGianBD;
        }
        if (thoiGianKT > 17) {
            gioSau17 = thoiGianKT - 12;
        }

        chiPhi = gioTruoc17 * 2500 + gioSau17*3000;
        return chiPhi;
    }
}

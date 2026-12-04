package B7;

import java.security.cert.X509CRL;
import java.util.Scanner;

public class bai116 {
    public static void main(String[] args) {
        // B1. Tao mang rong
        // B2. Cho nguoi dung nhap gia tri X
        // B3. Cho nguoi dung nhap cac phan tu cua mang
        // B4. Viet phuong thuc kiem tra so nguyen to
        // B5. Viet phuong thuc tim vi tri so nguyen to dau tien
        Scanner sc = new Scanner(System.in);
        System.out.println("moi ban nhap so luong phan tu cua mang");
        int n = sc.nextInt();

        int[] mang = new int[n];
        // Dien gia tri vao mang
        nhapMang(mang, n, sc);

        // nhan gia tri X tu nguoi dung
        System.out.println("moi nhap phan tu can chen vao mang");
        int X = sc.nextInt();
        int VT_SNT_DauTien = VT_SNT_DauTien(mang);
        if (VT_SNT_DauTien == -1) {
            System.out.println("Trong mang cua ban khong co chua so nguyen to");
        } else {
            chenXVaoTruocSoNguyenToDT(mang, X);
        }
    }

    public static void nhapMang(int[] mang, int n, Scanner sc) {
        for (int i = 0; i < mang.length; i++) {
            System.out.println("moi nhap gia tri cua mang tai phan tu thu: " + (i + 1));
            mang[i] = sc.nextInt();
        }
    }

    public static boolean KT_SNT(int number) {
        boolean kq = true;
        if (number < 2) {
            return false;
        }
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                kq = false;
                break;
            }
        }
        return kq;
    }

    public static int VT_SNT_DauTien(int[] mang) {
        int kq = -1;
        for (int i = 0; i < mang.length; i++) {
            if (KT_SNT(mang[i]) == true) {
                kq = i;
                break;
            }
        }
        return kq;
    }

    public static void chenXVaoTruocSoNguyenToDT(int[] mang, int ViTriX) {
        int[] mangMoi = new int[mang.length + 10];
        int VTDTMangMoi = 0;
        for (int i = 0; i < ViTriX-1; i++) {
            mangMoi[VTDTMangMoi] = mang[i];
            VTDTMangMoi++;  
        }
        VTDTMangMoi++;
        mangMoi[VTDTMangMoi] = mang[ViTriX];

        for (int i = ViTriX+1; i < mang.length; i++) {
            VTDTMangMoi++;
            mangMoi[VTDTMangMoi] = mang[i];        
        }

        for(int i=0; i<mangMoi.length; i++){
            System.out.println(mangMoi[i] + "    ");
        }
    }
}

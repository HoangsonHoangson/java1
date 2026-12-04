package B7;
import java.util.Scanner;

public class bai10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Moi ban nhap so luong phan tu cua mang: ");
        int n = sc.nextInt();

        int[] mang = new int[n];
        nhapMang(mang, n, sc);
        xoaPhanTuTaiViTriLeTrongMang(mang, n);

    }

    public static void nhapMang(int[] mang, int n, Scanner sc) {
        for (int i = 0; i < mang.length; i++) {
            System.out.println("moi nhap gia tri cua mang tai phan tu thu: " + (i + 1));
            mang[i] = sc.nextInt();
        }
    }

    public static void xoaPhanTuTaiViTriLeTrongMang(int[] mang, int n) {
        int[] mangMoi = new int[n];
        int viTriMangMoi = 0;
        for (int i = 0; i < mang.length; i++) {
            if (i % 2 == 0) {
                mangMoi[viTriMangMoi] = mang[i];
                viTriMangMoi++;
            }
        }
        System.out.println("Mang sau khi xoa: ");
        for (int i = 0; i < mangMoi.length; i++) {
            System.out.println(mangMoi[i] + "    ");
        }
    }
}

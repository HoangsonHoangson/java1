package B7;

import java.util.Scanner;

public class bai111 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Moi ban nhap so luong phan tu cua mangCu: ");
        int n = sc.nextInt();

        int[] mangCu = new int[n];
        nhapmangCu(mangCu, n, sc);
        int VTPhanTuLonNhat = timPhanTuCoViTriLonNhatTrongmangCu(mangCu);
        // System.out.println("lon nhat" + VTPhanTuLonNhat);
        xoaPhanTuTaiViTriLonNhatTrongmangCu(mangCu, n, VTPhanTuLonNhat);

    }

    public static void nhapmangCu(int[] mangCu, int n, Scanner sc) {
        for (int i = 0; i < mangCu.length; i++) {
            System.out.println("moi nhap gia tri cua mangCu tai phan tu thu: " + (i + 1));
            mangCu[i] = sc.nextInt();
        }
    }

    public static int timPhanTuCoViTriLonNhatTrongmangCu(int[] mangCu){
        int VTPhanTuLonNhatTrongmangCu = 0;
        int GTPhanTuLonNhatTrongmangCu = mangCu[0];
        for(int i=1; i< mangCu.length; i++){
            if(GTPhanTuLonNhatTrongmangCu < mangCu[i]){
                GTPhanTuLonNhatTrongmangCu = mangCu[i];
                VTPhanTuLonNhatTrongmangCu = i;
            }
        }
        return VTPhanTuLonNhatTrongmangCu;
    }

    public static void xoaPhanTuTaiViTriLonNhatTrongmangCu(int[] mangCu, int n, int VTPhanTuLonNhat) {
        int[] mangCuMoi = new int[n];
        int viTrimangCuMoi = 0;
        for (int i = 0; i < mangCu.length; i++) {
            if (i != VTPhanTuLonNhat) {         
                mangCuMoi[viTrimangCuMoi] = mangCu[i];
                viTrimangCuMoi++;
            }
        }
        System.out.println("mangCu sau khi xoa: ");
        for (int i = 0; i < mangCuMoi.length; i++) {
            System.out.println(mangCuMoi[i] + "    ");
        }
    }
}

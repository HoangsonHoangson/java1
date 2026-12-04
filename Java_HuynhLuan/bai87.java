import java.util.Scanner;

public class bai87 {
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap so luong phan tu cua mang: ");
        int n = sc.nextInt();
        int[] mang = new int[n];
        for(int i=0; i<n; i++){
            System.out.println("nhap gia tri tai phan tu thu " + (i+1) + " :");
            mang[i] = sc.nextInt();
        }

        System.out.println("nhap vao phan tu can dem so lan co trong mang");
        int x = sc.nextInt();
        System.out.println("Tong phan tu x lap lai tren mang la: " +  kiemTraPhanTuX(mang, x));
    }

    public static int kiemTraPhanTuX(int[] mang){
   
        int tong = 0;
        for(int i=0; i<mang.length; i++){
            if(laSoNguyenTo(mang[i])){
                tong = tong +i;
            }      
        }
        return tong;
    }




    public static int cucDai(int[] mang){
        int tong = 0;
        for(int i=1; i< mang.length -1; i++){
            if(mang[i] > mang[i-1] && mang[i] > mang[i+1]){
                tong = tong + i;
            }
        }
        return tong;
    }










    public static boolean laSoNguyenTo(int n){
        boolean kq = true;
        for(int i = 2; i < n; i++){
            if(n%i == 0) {
                kq = false;
            }
        }
        return kq;
    }
}

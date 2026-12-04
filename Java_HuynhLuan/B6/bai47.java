package B6;

import java.util.Scanner;

public class bai47 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.println("Moi ban nhap vao so nguyen duong n: ");
            n = sc.nextInt();
        } while (n < 0);
        // Toi day cac em lay duoc gia tri n chinh xac theo dieu kien cua de bai
        cacSoNguyenToCanTim(n);

    }

    public static void cacSoNguyenToCanTim(int n){
        int dem = 0;
        for(int i=2; i<=Integer.MAX_VALUE; i++){  
            if(dem == n){
                break;
            }
            if(laSoNguyenTo(i) == true){
                System.out.println(i + " la so nguyen to");
                dem++;
            }
        }
    }

    public static boolean laSoNguyenTo(int item){
        boolean ketQua = true;
        for(int j=2; j<item; j++){
            if(item%j == 0){
                ketQua = false;
                break;
            }
        }
        return ketQua;
    }
}

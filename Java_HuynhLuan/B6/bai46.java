package B6;

import java.util.Scanner;

public class bai46 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.println("Moi ban nhap vao so nguyen duong n: ");
            n = sc.nextInt();
        } while (n < 0);
        // Lay duoc gia tri n chinh xac theo de bai
        cacSoNguyenToNhoHonN(n);

    }

    public static void cacSoNguyenToNhoHonN(int n){
        for(int i=2; i<=n; i++){
            if(laSoNguyenTo(i) == true){
                System.out.println(i + " la so nguyen to");
                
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

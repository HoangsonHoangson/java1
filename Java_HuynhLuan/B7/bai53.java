package B7;

import java.util.Scanner;

public class bai53 {
    public static void main(String[] args) {
        // Input: Là một dãy số nguyên dương từ số A đến số B
        // Output: Là các số nguyên tố thuộc khoảng AB
        Scanner sc = new Scanner(System.in);
        System.out.println("Moi ban nhap so nguyen A: ");
        int soNguyenA = sc.nextInt();

        System.out.println("Moi ban nhap so nguyen B: ");
        int soNguyenB = sc.nextInt();
        // vALIDATION INPUT giong bai so 50
        // thuc hien goi ham uoc chung lon nhat
        int uscln = uocSoChungLonNhat(soNguyenA, soNguyenB);
        System.out.println("USLN la: " + uscln);
        // thuc hien goi ham boi chung nho nhat (SV tu lam)
    }
    // viet ham uoc chung lon nhat
    public static int uocSoChungLonNhat(int so1, int so2){
        int uscln = 0;
        
        for(int i=1; i< Math.max(so1, so2); i++){
            if(so1%i == 0 && so2%i == 0){
                uscln = i;
            }
        }
        return uscln;
    }
    // viet ham boi chung nho nhat (SV tu lam)
}

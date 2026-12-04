package B4;
import java.util.Scanner;

public class bai23 {
    public static void main(String[] args) {
        // kiểm tra số chính phương
        // B1. Căn số cần kiểm ra. VD1: sqrt(9) = 3    VD2: sqrt(10) = 3.3
        // B2. Convert về số nguyên. VD1: 3            VD2: 3
        // B3. Bình phương số đã căn. VD1: 9           VD2: 9
        // B4. So sánh số đi kiểm tra với số cuối.
        // - Nếu hai số bằng nhau thì là số chính phương. VD1: là số chính phương
        // - Nếu hai số không bằn nhau thì không phải là số chính phương. VD2: Không phải là số chính phương

        Scanner sc = new Scanner(System.in);
        System.out.println("moi ban nhap vao so can kiem tra: ");
        int soNguyen = sc.nextInt();
        double canSo = Math.sqrt(soNguyen);
        if(soNguyen == canSo*canSo){
            System.out.println("So ban da nhap la so chinh phuong");
        }
        else{
            System.out.println("so ban da nhap khong phai la so chinh phuong");
        }
    }
}

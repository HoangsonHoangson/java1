package B2;

import java.util.Scanner;

public class bt6 {
    // Tao ra phuong thuc main va tat ca code phai dat trong day (Tinh tới thời điểm hiện tại)
    public static void main(String args[]){
        // Input: Giá trị nhiệt độ Float
        // Output: Giá trị nhiệt độ C

        // Đầu vào người dùng nhập
        double F,C;
        Scanner sc = new Scanner(System.in);
        System.out.println("Moi ban nhap vao nhiet do F");
        F = sc.nextDouble();
        // Xử lý theo công thức cho trước
        C = (5/9)*(F-32);
        // In ra kết quả
        System.out.println("Nhiet do C tuong ung la: " + C );
    }
}

package B4;

import java.util.Scanner;

public class bai25 {
    public static void main(String[] args) {
        // Viết chương trình liệt kê các ước của một số nguyên
        Scanner sc = new Scanner(System.in);
        System.out.println("Moi ban nhap vao mot so nguyen");
        int soNguyen = sc.nextInt();
        // truyền vào vòng lặp ba tham số: tham số bắt đầu, tham số kết thúc, bước nhảy
        // i++ đồng nghĩa là i = i+1
        int dem = 0;
        for(int i=1; i<=soNguyen; i++){
            if(soNguyen%i == 0){
                dem++;
            }
        }
        System.out.println("Tong so uoc la: " + dem);
    }
}

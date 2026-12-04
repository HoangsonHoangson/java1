package B1;

import java.util.Scanner;

public class bt4 {
    public static void main(String[] args) {
        // nhap vao hai so nguyen duong a,b tư ban phim
        // Để nhập vào từ bàn phím thì thông qua đối tượng scanner
        // Để nhập và thì cần tạo biến để lưu, a và b là kiểu số nguyên nên chọn int
        // cứu pháp khởi tạo đối tượng sẽ sử dụng từ khóa new
        Scanner sc = new Scanner(System.in);
        int soA, soB;
        double phanDu, phanNgyen;

        System.out.println("moi nhap vao so thu nhat: ");
        soA = sc.nextInt(); 

        System.out.println("Moi nhap vao so thu hai: ");
        soB = sc.nextInt();

        phanNgyen = soA/soB;
        phanDu = soA%soB;

        System.out.println("soA + Phan nguyen la: " + phanNgyen);
        System.out.println(soA + " % " + soB + " = " + phanDu);
        System.out.println(soA + " / " + soB + " = " + phanNgyen);
    }
}

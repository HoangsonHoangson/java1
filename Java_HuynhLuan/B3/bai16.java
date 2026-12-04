package B3;

import java.util.Scanner;

public class bai16 {
    public static void main(String[] args) {
        // giai phuong hai bac hai
        // nguoi dung nhap vao a,b,c
        // denta = b*b - 4ac
        // Truong hop delta < 0 => vo nghiem
        // Truong hop delta = 0 => co nghiem kep x = -n/2a
        // Truong hop delta >0 => pt co 2 nghiem pb => x1 = (-b-sqrt(delta))/2a; x1 = (-b + sqrt(delta))/2a
        // Hien thi nghiem ra man hinh

        double ts1,ts2,ts3;
        double delta;
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap vao tham so thu 1: ");
        ts1 = sc.nextDouble();

        System.out.println("Nhap vao tham so thu 2: ");
        ts2 = sc.nextDouble();

        System.out.println("Nhap vao tham so thu 3: ");
        ts3 = sc.nextDouble();

        delta = Math.pow(ts2, 2) - 4*ts1*ts3;

        if(delta < 0){
            System.out.println("Phuong trinh vo nghiem");
        }
        else if(delta > 0){
            // 2 nghiem pb
            System.out.println("Phuong trinh co 2 nghiem phan biet. \n x1 = " + 
            ((-ts2-Math.sqrt(delta))/2*ts1) + "\n x2 = " + ((-ts2+Math.sqrt(delta))/2*ts1));
        }
        else{
            // nghiem kep
            System.out.print("Phuong trinh co nghiem kep: " + (-ts2/2*ts1));
        }

    }
}

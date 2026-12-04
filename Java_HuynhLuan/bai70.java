import java.util.Scanner;

public class bai70 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("moi ban nhap vao so luong phan tu : ");
        int n = sc.nextInt();

        int[] mangCuaPhong = new int[n];
        for (int i = 0; i <= n - 1; i++) {
            System.out.print("moi ban nhap gia tri tai phan tu thu " + (i + 1) + ": ");
            mangCuaPhong[i] = sc.nextInt();
        }
        for (int i = 0; i <= n - 1; i++) {
            if (mangCuaPhong[i] % 2 == 0 && mangCuaPhong[i] < 20) {
                System.out.print(mangCuaPhong[i] + "  ");
            }
        }
    }

}

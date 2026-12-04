import java.util.Scanner;

public class bai64 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Moi ban nhap so luong phan tu cua mang: ");
        int soLuongPTCuaMang = sc.nextInt();
        // Gọi hàm tạo mảng
        nhapMang(soLuongPTCuaMang);
    }

    public static void nhapMang(int n){
        int[] arr = new int[n]; // tạo ra mang rong chua toi da n phan tu
        for(int i=0; i<= n-1; i++){ // duyệt mảng từ 0 cho cuối mang
            arr[i] = 0;
        }
    }
}

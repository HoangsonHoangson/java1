import java.util.Scanner;

public class bai63 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Moi ban nhap so luong phan tu cua mang: ");
        int soLuongPTCuaMang = sc.nextInt();
        // Gọi hàm tạo mảng
        nhapXuatMang(soLuongPTCuaMang, sc);

    }

    public static void nhapXuatMang(int n, Scanner sc){
        int[] arr = new int[n]; // tạo ra mang rong chua toi da n phan tu
        for(int i=0; i<= n-1; i++){ // duyệt mảng từ 0 cho cuối mang
            System.out.println("Moi ban nhap vao gia tri phan tu thu: " + (i+1));
            arr[i] = sc.nextInt();
        }
        // mảng đã có giá trị, do người dùng nhập
        // xuất các phần tử của mảng
        for(int i=0; i<=n-1; i ++){
            System.out.println(arr[i] + "  >>  ");
        }
    }
}

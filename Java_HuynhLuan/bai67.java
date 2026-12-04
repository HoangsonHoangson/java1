import java.util.Random;

public class bai67 {
    public static void main(String[] args) {
        Random rd = new Random();
        int soLuongPTCuaMang = rd.nextInt(100); // ngẫu nhiên từ 1->99
        // Gọi hàm tạo mảng
        nhapXuatMang(soLuongPTCuaMang, rd);
    }

    public static void nhapXuatMang(int n, Random rd) {
        int[] mangCuaPhong = new int[n]; // tạo ra mang rong chua toi da n phan tu
        for (int i = 0; i <= n - 1; i++) { // duyệt mảng từ 0 cho cuối mang
            if (i == 0) {
                mangCuaPhong[i] = rd.nextInt(100);
            } else {
                mangCuaPhong[i] = mangCuaPhong[i - 1] + rd.nextInt(100);
            }

        }
        // mảng đã có giá trị, do người dùng nhập
        // xuất các phần tử của mảng
        for (int i = 0; i <= n - 1; i++) {
            System.out.print(mangCuaPhong[i] + "  >>  ");
        }
    }
}

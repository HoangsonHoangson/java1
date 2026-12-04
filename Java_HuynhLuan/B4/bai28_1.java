package B4;

public class bai28_1 {
    public static void main(String[] args) {
        // kiểm tra một số có phải số hoàn thiện không
        // Lấy ví dụ: 6 => 1,2,3 => tổng 1,2,3 = 6 => số 6 là số hoàn thiện

        int soCanKT = 6;
        int dem = 0;
        for (int i = 1; i < soCanKT; i++) {
            if (soCanKT % i == 0) {
                dem = dem + i;
            }
        }

        if (dem == soCanKT) {
            System.out.println("Day la so hoan thien");
        } else {
            System.out.println("Day khong phai la so hoan thien");
        }
    }
}

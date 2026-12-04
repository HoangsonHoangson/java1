public class bai78 {
    public static void main(String[] args) {
        int[] mang = new int[] {
                10, 20, 30, 40, 20,
                11, 13, 17, 19, 50,
                60, 70, 80, 90, 100,
                12, 14, 15, 16, 18
        };
        // chạy qua tất cả các phần từ của mảng, để thực hiện việ kiểm tra số âm
        boolean checkSoAm = false;
        for (int i = 0; i < mang.length; i++) {
            if (laSoAm(mang[i]) != -1) {
                checkSoAm = true;
                System.out.println("Vi tri so am dau tien " + (i + 1) + "la: " + mang[i]);
                break;
            }
        }
        if (checkSoAm == false) {
            System.out.println("trong mang khong co so am");
        }
    }

    public static int laSoAm(int n) {
        if (n < 0) {
            return n;
        }
        return -1;
    }
}

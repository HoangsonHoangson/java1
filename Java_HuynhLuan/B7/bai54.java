package B7;

public class bai54 {
    public static void main(String[] args) {
        int n = 5;
        double nghichDaoGT = NDGT(n);
        System.out.println("ket qua la: " + nghichDaoGT);
    }

    public static double NDGT(int n) {
        double ketQua = 0;
        int tong = 1;
        if (n == 0 || n == 1) {
            return ketQua = 1;
        } else {
            int i = 1;
            do {
                tong = tong * i;
                i++;
            } while (i <= 5);
        }
        return 1/tong;
    }
}

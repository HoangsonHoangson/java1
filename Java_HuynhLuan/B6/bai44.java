package B6;

public class bai44 {
    public static void main(String[] args) {
        // Luu y: chieu dai va chieu rong SV cho nhap vao tu ban phim
        double chieuDai = 10;
        double chieuRong = 5;
        tinhDienTich(chieuDai, chieuRong);
        tinhChuVi(chieuDai, chieuRong); 
    }

    public static void tinhDienTich(double cd, double cr){
        double dienTich = cd*cr;
        System.out.println("Dien tich hinh chu nhat la: " + dienTich);
    }

    public static void tinhChuVi(double cd, double cr){
        double chuVi = (cd+cr)*2;
        System.out.println("Chu vi hinh chu nhat la: " + chuVi);
    }
}

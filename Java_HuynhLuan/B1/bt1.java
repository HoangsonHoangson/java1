package B1;

import java.util.Scanner;

public class bt1 {
    public static void main(String args[]){
        // Lưu số nguyên: int                || VD: 2
        // Lưu số thực: float, double        || VD: 1.5
        // Lưu chuỗi: String                 || VD: "Dạ thưa thầy"
        // Kiểu Logic: Boolean               || Luôn luôn trả về một trong hai kết quả

        // Để lưu trữ một giá trị, phải khai báo biến
        // VD: Lưu trữ tên. Tên là kiểu chuỗi -> String name = "Nguyễn Văn A";
        // Để nhập dữ liệu từ bàn phím thì ta sư dụng đối tượng Scanner
        // Tạo đối tượng Scanner có tên là nhapTuBanPhim
        Scanner nhapTuBanPhim = new Scanner(System.in);
        // Lay cac thong tin tu nguoi dung qua ban phim

        // Tao noi luu tru dũ lieu tu nguoi dung nhap => biến
        String hoTen;
        String MSSV;
        String lop;
        String SĐT;
        String gioiTinh;

        // Yeu cau nguoi dung nhap
        System.out.println("Moi bac nhap vao ho va ten");
        hoTen = nhapTuBanPhim.nextLine();

        System.out.println("Moi bac nhap vao MSSV");
        MSSV = nhapTuBanPhim.nextLine();

        System.out.println("Moi bac nhap vao lop");
        lop = nhapTuBanPhim.nextLine();

        System.out.println("Moi bac nhap vao SĐT");
        SĐT = nhapTuBanPhim.nextLine();

        System.out.println("Moi bac nhap vao gioi tinh");
        gioiTinh = nhapTuBanPhim.nextLine();

        // Thực hiện in các giá trị của biến ra màn hình
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Ma so sinh vien: " + MSSV);
        System.out.printf("So dien thoai: %-25s Gioi tinh: %s", SĐT, gioiTinh);
        System.out.println("Lop: " + lop);
        nhapTuBanPhim.close();
    }
}

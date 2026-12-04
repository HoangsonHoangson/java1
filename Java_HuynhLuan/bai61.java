import java.util.Scanner;

public class bai61 {
    // Tu dong so 5->41 các bước như sau: nhận một số tại hàm nhập, 
    // hàm nhập thực kiểm tra đúng điều kiện dương và nguyên thì trả về kết quả n, 
    // còn không yêu cầu người dùng nhập lại. 
    // kiểm tra duong và nguyên tại hai hàm bên dưới.
    public static void main(String[] args) {
        // Nhap vao so n -> nguyen + duong -> khong thoa dieu kien -> nhap lai
        // Xay dung phuong thuc kiem tra co phai la so nguyen to khong -> co/ khong
        // dua vao ham main
        double n = nhap();
        cacSoNguyenToDenN(n);
    }

    public static double nhap() {
        double n;
        Scanner nhapGiaTriTuBanPhim = new Scanner(System.in);
        System.out.println("Moi bac nhap vao so nguyen duong de kiem tra: ");
        n = nhapGiaTriTuBanPhim.nextDouble();
        do {
            if (!kiemTraSoDuong(n) || !kiemTraSoNguyen(n)) {
                System.out.println("Moi bac nhap lai so nguyen duong, nhap sai roi bac oi: ");
                n = nhapGiaTriTuBanPhim.nextDouble();
            }
        } while (!kiemTraSoNguyen(n) || !kiemTraSoDuong(n)); // So nguoi dung nhap phai khong nguyen hoac khong duong
        return n;
    }

    public static boolean kiemTraSoDuong(double n) {
        boolean ketQua = false;
        if(n>0){
            ketQua = true;
        }
        return ketQua;
    }

    public static boolean kiemTraSoNguyen(double n) {
        boolean ketQua = false;
        if(n == (int)n){ // 5 == 5 |||||||| 5.3 == 5
            ketQua = true;
        }
        return ketQua;
    }
    // lấy ra các số nguyên tố trong khoảng từ 1->n
    public static void cacSoNguyenToDenN(double n){
        for(int i=1; i<=n; i++){
            if(kiemTraSoNguyenTo(i)){
                System.out.println(i + " la so nguyen to");
            }
            else{
                System.out.println(i + " khong la so nguyen to");
            }
        }
    }
    // kiểm tra một số có phải là số nguyên tố không
    public static boolean kiemTraSoNguyenTo(double phanTu){
        boolean ketQua = true;
        for(int i=2; i<phanTu; i++){
            if(phanTu % i == 0){
                ketQua = false;
                break;
            }
        }
        return ketQua;
    }

}

public class bai76 {
    public static void main(String[] args) {
        int[] mang = new int[] {
                10, 20, 30, 40, 20, 
                11, 13, 17, 19, 50, 
                60, 70, 80, 90, 100, 
                12, 14, 15, 16, 18 
        };
        // chạy qua tất cả các phần từ của mảng, để thực hiện việ kiểm tra số nguyên tố
        for(int i=0; i< mang.length; i++){
            if(laSoNguyenTo(mang[i]) && mang[i] > 23){
                System.out.println("so nguyen to tai vi tri so " + (i+1) + "la: " + mang[i]);    
            }
        }
    }

    public static boolean laSoNguyenTo(int n){
        boolean kq = true;
        for(int j=2; j<n; j++){
            if(n%j == 0){
                kq = false;
                break;
            }
        }
        return kq;
    }
}

public class bai62 {
    public static void main(String[] args) {
    
        int n = 4;// lay cho toi bon so hoan thien dau tien trong day so thuc
        int i=1;
        int tongCacConSoHTTimDuoc = 0;
        // 0<=4
        while(tongCacConSoHTTimDuoc <= n){ // Vong lap se hoat dong khi thoa dieu kien, dieu kien la chua tim du so luong ve cac so thien cho nguoi dung      
            if(kiemTraSoHT(i)){
                System.out.println("So hoan thien trong khoang la: " + i);
                tongCacConSoHTTimDuoc++;
            }
            i++;
        }
    }

    public static boolean kiemTraSoHT(int item){
        boolean ketQua = false;
        int tong = 0;
        for(int i=1; i<item; i++ ){
            if(item%i==0){
                tong = tong + i;
            }
        }
        if(tong == item){
            ketQua = true;
        }
        return ketQua;
    }
}

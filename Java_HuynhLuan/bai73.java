public class bai73 {
    public static void main(String[] args) {
        int x = 60;
        int[] mang = new int[] {10, 20, 30, 40, 20};
        boolean timThay = false;
        for(int i=0; i<mang.length; i++){
            if(mang[i] == x){
                System.out.println("Tai vi tri thu: " + i);
                timThay = true;
            }
        }
        if(timThay == false){
            System.out.println("Khong tim thay vi tri phan tu x trong mang");
        }
    }
}

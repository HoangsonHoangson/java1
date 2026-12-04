public class bai74 {
    public static void main(String[] args) {
        int min = Integer.MAX_VALUE;
        int[] mang = new int[] {10, 20, 30, 40, 20};

        for(int i=0; i<mang.length; i++){
            if(mang[i] < min){
                min = mang[i];
            }
        }
        System.out.println("so nho nhat trong mang la: " + min);
    }
}

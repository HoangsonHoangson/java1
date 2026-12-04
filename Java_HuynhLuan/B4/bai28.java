package B4;

public class bai28 {
    public static void main(String[] args) {
        int a = 8;
        int b = 16;
        int ucln = 1;

        for(int i=1; i<=a&&i<=b; i++){
            if(a%i==0 && b%i==0){
                ucln = i;
            }
        }
        System.out.println("uoc chung lon nhat: " + ucln);
    }
}

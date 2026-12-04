package B7;

public class bai55 {
    public static void main(String[] args) {
        // lay so nguyen 1 vaf so nguyen 2 tu nguoi dung;
        int soNguyen1 = 10; 
        int soNguyen2 = 20;
        HD(soNguyen1, soNguyen2);
    }
    
    public static void HD(int a, int b){
        int c;
        c = a;
        a = b;
        b = c;

        System.out.println("Gia tri sau khi hoan doi: ");
        System.out.println("A la: " + a);
        System.out.println("B la: " + b);
    }
}

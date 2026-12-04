package B3;
public class bai15 {
    public static void main(String[] args) {
        // giai phuong trinh bac nhat
        // phuong trinh bac nhat vo nghiem khi he so a=0 va b!=0
        // phuong trinh bac nhat vo so nghiem kho he so a=0 va b =0
        // phuong trinh bac nhat co mot nghiem x = -b/a

        int a,b;
        a=0;
        b=0;

        if(a==0){
            if(b==0){
                System.out.println("Phuong trinh vo so nghiem");
            }
            else{
                System.out.println("Phuong trinh vo nghiem");
            }
        }
        else{
            System.out.println("Nghiem phuong trinh: " + (-b/a));
        }
    }
}

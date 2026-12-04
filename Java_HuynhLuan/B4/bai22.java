package B4;

import java.util.Scanner;

public class bai22 {
    // Input: ba cạnh tương ứng ba số nguyên dương
    // Output: Có phải là tam giác không, nếu là tam giác thì là tam giác gì
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Moi ban nhap vao so nguyen a");
        int canhA = sc.nextInt();

        System.out.println("Moi ban nhap vao so nguyen b");
        int canhB = sc.nextInt();

        System.out.println("Moi ban nhap vao so nguyen c");
        int canhC = sc.nextInt();

        if((canhA + canhB > canhC) && (canhB + canhC > canhA) && (canhA + canhC > canhB)){
            // là tam giác
            if(canhA == canhB || canhB == canhC || canhA == canhC){
                // kiểm tra cân đều
                if(canhA == canhB && canhA == canhC){
                    // Kiem tra đều
                    System.out.println("Đây là tam giác đều");
                }
                else{
                    System.out.println("Đây là tam giác cân");
                }
            }
            else if((canhA*canhA == canhB*canhB + canhC*canhC) || 
                    (canhB*canhB == canhA*canhA + canhC*canhC) || 
                    (canhC*canhC == canhA*canhA + canhB*canhB)){
                // Kiểm tra vuông
                System.out.println("Đây là tam giác vuông");
            }
            else{
                // thường
                System.out.println("Đây là tam giác thường.");
            }
        }
        else{
            // Không phải là tam giác
            System.out.println("Ba canh cua ban khong tao thanh tam giac.");
        }
    }
}

package B3;

public class bai14 {
    public static void main(String[] args) {
        // Input: a,b,c
        // Output: a->b->c ; a->c->b; b->a->c ; b->c->a; c->a->b; c->b->a
        int a, b, c;
        a = 14;
        b = 14;
        c = 9;

        if (a >= b && a >= c) {
            // A lon nhat
            if (b > c) {
                // a b c
                System.out.println(a + "\t" + b + "\t" + c);
            } else {
                // a c b
                System.out.println(a + "\t" + c + "\t" + b);
            } 
        } else if (b >= a && b >= c) {
            // B lon nhat
            if (a > c) {
                // b a c
                System.out.println(b + "\t" + a + "\t" + c);
            } else {
                // b c a
                System.out.println(b + "\t" + c + "\t" + a);
            }
        } else {
            // C lon nhat
            if (a > b) {
                // c a b
                System.out.println(c + "\t" + a + "\t" + b);
            } else {
                // c b a
                System.out.println(c + "\t" + b + "\t" + a);
            }
        }
    }
}

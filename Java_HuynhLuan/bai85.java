public class bai85 {
    public static void main(String[] args) {
        int[] mang = new int[] {
                10, 20, 30, 40, 20,
                11, 13, 17, 19, 50,
                60, 70, 80, 90, 100,
                12, 14, 15, 16, 18
        };

        timvaThayThe(mang);
    }

    public static void timvaThayThe(int[] mangA) {
        // giá trị mảng ban đầu
        System.out.println("Gia tri mang ban dau");
        for (int i = 0; i < mangA.length; i++) {
            System.out.println("Vi tri " + (i + 1) + " co gia tri: " + mangA[i]);
        }
        int max = Integer.MIN_VALUE;
        int viTriMax=0;
        int giaTriMax=0;

        int min = Integer.MAX_VALUE;
        int viTriMin=0;
        int giaTriMin=0;
        for (int i = 0; i < mangA.length; i++) {
            if (max < mangA[i]) {
                max = mangA[i];
                viTriMax = i;
                giaTriMax = mangA[i];
            }
            if (min > mangA[i]) {
                min = mangA[i];
                viTriMin = i;
                giaTriMin = mangA[i];
            }
        }
        mangA[viTriMax] = giaTriMin;
        mangA[viTriMin] = giaTriMax;
        // giá trị mảng sau khi hoán đổi
        System.out.println("\n \n");
        System.out.println("gia tri mang sau khi hoan doi");
        for (int i = 0; i < mangA.length; i++) {
            System.out.println("Vi tri " + (i + 1) + " co gia tri: " + mangA[i]);
        }
    }
}

import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int a[] = new int[3];

        System.out.print("poinMenti : " );
        for (int i = 0; i < a.length; i++) {
            a[i] = s.nextInt();
        }
        System.out.print("bonus = ");
        int b = s.nextInt();

        System.out.println("Total Poin Batch : " + totalPoinBatch(a, b));
    }

    static int totalPoinBatch(int[] poin, int b) {
        int c = 0;
         for (int i = 0; i < poin.length; i++) {
            c += poin[i];
         }
         return c + b;
    }
}

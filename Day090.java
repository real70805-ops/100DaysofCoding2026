import java.util.Scanner;

public class Days88 {

   static int kali(int a, int b) {
     return a * b;
   }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = kali(in.nextInt(), in.nextInt());
        System.out.print(a);
      
    }
}

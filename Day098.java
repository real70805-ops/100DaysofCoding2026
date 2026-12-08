import java.util.Scanner;
public class main {
    public static void main(String[] rei) {
        Scanner s = new Scanner(System.in);
		int n = s.nextInt();

		for (int i = 2; i <= n; i++) {
			boolean a = true;
			for (int j = 2; j < i; j++) {
				if (i % j == 0 && i != 2) {
					a = false;
					break;
				}
 			}
			if (a) {
				System.out.print(i + " ");
			}
		}
      }
}
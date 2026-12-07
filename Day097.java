public class main {
    public static void main(String[] rei) {
        for (int i = 0; i <= 5; i++) {
			System.out.print(fibonaci(i) + " ");
		}
      }
	
	static int fibonaci(int a) {
		if (a == 0) return 0;
		if (a == 1) return 1;
		return fibonaci(a-1) + fibonaci(a-2);
	}
	
}
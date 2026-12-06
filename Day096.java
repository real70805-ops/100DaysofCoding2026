public class main {
    public static void main(String[] rei) {
        System.out.print(faktorial(5));
      }

	static int faktorial(int a) {
		if (a == 1) {
			return a;
		}
		return a * faktorial(a-1);
	}
}
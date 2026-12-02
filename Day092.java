import java.util.Scanner;
public class main {
	
  public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
	  sapa("Zan", 5);
  }

	static void sapa(String nama, int batas) {
		for (int i = 1; i <= batas; i++) {
			System.out.println("Hay, " + nama);
		}
	}
}
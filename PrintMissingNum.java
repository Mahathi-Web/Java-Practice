package Arrays;

public class PrintMissingNum {
	public static void main(String[] args) {
		int[] a = { 1, 4, 6, 9 };
		for (int i = 0, m = 1; i < a.length; i++) {
			if (a[i] != m) {
				System.out.println(m + "");
				i--;
				m++;
			}
		}
	}
}

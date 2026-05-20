package Number;

public class Even_Num {
	public static void main(String[] args) {
		int start = 1, end = 100;
//		👉 it must run EVERY iteration
//		👉 not only when condition is true
		while (start <= end) {
			if (start % 2 == 0) {
				System.out.println(start + " ");
			}
			start++;
		}
	}
}

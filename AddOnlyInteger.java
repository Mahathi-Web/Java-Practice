package Arrays;

public class AddOnlyInteger {
	public static void main(String[] args) {

		char[] a = { 'e', '1', '2', '0', 'd', '5', '2' };
		int sum = 0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] >= '0' && a[i] <= '9') {
				sum += a[i] - '0';
			} else {

			}
		}
		System.out.println("Sum of integers " + sum);
	}
}

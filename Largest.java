package Arrays;

public class Largest {
	public static void main(String[] args) {
		int[] a = { 4, 6, 11, 21 };
		int largest = Integer.MIN_VALUE;

		for (int i = 0; i < a.length; i++) {
			if (a[i] > largest) {
				largest = a[i];
			}
		}
		System.out.println("Largest of the Array: " + largest);
	}
}

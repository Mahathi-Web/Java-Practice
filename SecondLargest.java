package Arrays;

public class SecondLargest {
	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 12, 14, 21 };
		int largest = Integer.MIN_VALUE;
		int secondlargest = Integer.MIN_VALUE;
		for (int i = 0; i < a.length; i++) {
			if (a[i] > largest) {
				secondlargest = largest;
				largest = a[i];
			}
		}
		System.out.println("Second Largest of the Array is: " + secondlargest);
	}
}

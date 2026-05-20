package Arrays;

import java.util.Scanner;

public class NthLargest {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5, 6, 7 };
		System.out.println("Enter n ");
		int n = sc.nextInt();
		int largest = Integer.MIN_VALUE;
		for (int i = 1; i <= n; i++) {
			largest = findlargest(a);
			replacelargest(a, largest);
		}
		if (largest != Integer.MIN_VALUE) {
			System.out.println(largest);
		} else {
			System.out.println("Not valid");
		}

	}

	public static int findlargest(int[] a) {
		int largest = Integer.MIN_VALUE;
		for (int i = 0; i < a.length; i++) {
			if (a[i] > largest) {
				largest = a[i];
			}
		}
		return largest;
	}

	public static void replacelargest(int[] a, int largest) {
		for (int i = 0; i < a.length; i++) {
			if (a[i] == largest) {
				a[i] = Integer.MIN_VALUE;
			}
		}
	}
}

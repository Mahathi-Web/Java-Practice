package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class NthRotation {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5, 6 };
		System.out.println("Enter n");
		int n = sc.nextInt();
		for (int k = 1; k <= n; k++) {
			int first=a[0];
			for (int i = 1; i < a.length; i++) {
				a[i-1]=a[i];
			}
			a[a.length-1]=first;
		}

		System.out.println(Arrays.toString(a));
	}
}

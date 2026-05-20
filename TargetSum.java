package Arrays;

import java.util.Scanner;

public class TargetSum {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5 };
		int l = 0, r = a.length - 1;
		System.out.println("Enter target");
		int target = sc.nextInt();
		while (l < r) {
			if (a[l] + a[r] == target) {
				System.out.println(a[l] + "," + a[r]);
				l++;
				r--;
			} else if (a[l] + a[r] > target) {
				r--;
			} else {
				l++;
			}
		}
	}
}

package Search;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5, 7 };
		System.out.println("Enter target to find");
		int target = sc.nextInt();
		int search = binarysearch(a, target);
		System.out.println(target + " found at " + search);
	}

	public static int binarysearch(int[] a, int target) {
		int l = 0, r = a.length - 1;
		int mid = (l + r) / 2;
		for (int i = 0; i < a.length; i++) {
			if (a[i] == target) {
				return i;
			} else if (a[i] > target) {
				r = mid - 1;
			} else {
				l = mid + 1;
			}
		}
		return -1;
	}
}

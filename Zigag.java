package Arrays;

import java.util.Arrays;

public class Zigag {
	public static void main(String[] args) {
		int[] a = { 1, 3, 5, 7 };
		int[] b = { 2, 4, 6, 8 };
		int[] zig = new int[a.length + b.length];
		for (int i = 0, x = 0, y = 0; i < zig.length; i++) {
			if (i % 2 == 0) {
				zig[i] = a[x++];
			} else {
				zig[i] = b[y++];
			}
		}
		System.out.println(Arrays.toString(zig));
	}
}



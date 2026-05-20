package Arrays;

import java.util.Scanner;

public class First_Last_Occurence {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Enter number to find");
		int ele = sc.nextInt();
		int[] a = { 2, 3, 4, 5, 6, 3, 4, 2, 5, 6 };
		findOccurence(a, ele);
	}

	public static void findOccurence(int[] a, int ele) {
		int first = -1;
		int last = -2;
		for (int i = 0; i < a.length; i++) {
			if (a[i] == ele) {
				if (first == -1) {
					first = i;
				}
				last = i;
			}
		}
		System.out.println(ele + "'s first occurence is " + first);
		System.out.println(ele + "'s last occurence is " + last);
	}
}

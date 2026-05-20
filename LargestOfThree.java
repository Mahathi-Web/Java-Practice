package Number;

import java.util.Scanner;

public class LargestOfThree {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.print("Enter a: ");
		int a = sc.nextInt();
		System.out.print("Enter b:");
		int b = sc.nextInt();
		System.out.print("Enter c:");
		int c = sc.nextInt();
		if (a >= b && a >= c) {
			System.out.println(a + " is the largest");
		} else if (b >= c && b >= a) {
			System.out.println(b + " is the largest");
		} else {
			System.out.println(c + " is the largest");
		}
	}
}

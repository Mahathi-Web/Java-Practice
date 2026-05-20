package Number;

import java.util.Scanner;

public class Fibonacci {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Enter a number");
		int num = sc.nextInt();
		int n1 = 0, n2 = 1, n3 = 0;
		for (int i = 1; i <= num; i++) {
			n1 = n2;
			n2 = n3;
			n3 = n1 + n2;
			System.out.print(n3 + "");
		}
	}
}

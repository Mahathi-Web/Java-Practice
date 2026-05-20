package Number;

import java.util.Scanner;

public class Palindrome {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Enter a number");
		int num = sc.nextInt();
		int temp = num;
		int pali = 0;
		while (temp > 0) {
			int tlast = temp % 10;
			pali = (pali * 10) + tlast;
			temp /= 10;
		}
		if (pali == num) {
			System.out.println(pali + " is a Palindrome");
		} else {
			System.out.println(pali + " is not a Palindrome");
		}
	}
}

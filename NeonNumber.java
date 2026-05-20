package Number;

import java.util.Scanner;

public class NeonNumber {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Enter a number");
		int num = sc.nextInt();
		
		int square = num*num;
		int sum = 0;
		while (square > 0) {
			int last = square % 10;
			sum += last;
			square /= 10;
		}

		if (sum == num) {
			System.out.println(num + " is Neon Number");
		} else {
			System.out.println(num + " is not a Neon number");
		}

	}
}

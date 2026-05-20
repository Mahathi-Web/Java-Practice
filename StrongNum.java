package Number;

import java.util.Scanner;

public class StrongNum {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Enter a Number");
		int num = sc.nextInt();
		int temp = num;
		int SumOfFact = 0;
		// if num 145 addition of there factorial equals to num

		while (temp > 0) {
			int last = temp % 10;

			int res = factorial(last);

			SumOfFact += res;
			temp /= 10;

		}

		if (SumOfFact == num) {
			System.out.println(num + " is a Strong Number");
		} else {
			System.out.println(num + " Not a Strong Number");
		}

	}

	public static int factorial(int last) {
		int fact = 1;
		for (int i = 1; i <= last; i++) {
			fact = fact * i;
		}
		return fact;
	}

}

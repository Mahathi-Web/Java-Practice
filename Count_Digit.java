package Number;

import java.util.Scanner;

public class Count_Digit {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Enter a number");
		int num = sc.nextInt();
		int count = 0;
		if (num == 0) {
			count = 1;
			System.out.println("count of num is " + count);
		} else {
			while (num > 0) {
				int last = num % 10;
				count++;
				num /= 10;
			}
		}
		System.out.println(count + " is the digit count");
	}
}

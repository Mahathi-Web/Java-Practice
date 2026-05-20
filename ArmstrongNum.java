package Number;

import java.util.Scanner;

public class ArmstrongNum {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Enter a number");
		int num = sc.nextInt();
		int num1 = num;
		int num2 = num;
		int count = 0;
		int res = 0;
		int sum = 0;
		while (num1 > 0) {
			num1 /= 10;
			count++;
		}
		int finalcount = count;
		while (num2 > 0) {
			int lastdigit = num2 % 10;
			res = (int) Math.pow(lastdigit, finalcount);
			sum += res;
			num2 /= 10;
		}
		if (num == sum) {
			System.out.println(num + " is Armstrong Number");
		} else {
			System.out.println(num + " is not a Armstrong Number");
		}

	}
}

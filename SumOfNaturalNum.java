package Number;

import java.util.Scanner;

public class SumOfNaturalNum {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Enter a number");
		int n = sc.nextInt();
		int sum=0;
		for (int i = 1; i <= n; i++) {
			sum+=i;
		}
		System.out.println(sum + " is the Sum Of Numbersss!! ");
	}
}

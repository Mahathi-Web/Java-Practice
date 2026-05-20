package Number;

import java.util.Scanner;

public class PrimeNumRange {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Enter start");
		int start = sc.nextInt();
		System.out.println("Enter end");
		int end = sc.nextInt();
		int sum=0;
		for (int i = start; i <= end; i++) {
			if (isPrime(i)) {
				System.out.println(i);
				sum+=i;
			}
		}
		System.out.println(sum+" of prime numbers");
	}

	public static boolean isPrime(int num) {
		if (num == 0 || num == 1) {
			return false;
		}
		for (int j = 2; j <= num / 2; j++) {
			if (num % j == 0) {
				return false;
			}
		}
		return true;
	}
}

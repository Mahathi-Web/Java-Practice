package Arrays;

public class TotalPrime {
	public static void main(String[] args) {

		int[] a = { 13, 5, 7, 11 };
		int sum = 0;
		for (int i = 0; i < a.length; i++) {
			if (isprime(a[i])) {
				sum += a[i];
			}
		}
		System.out.println(sum + " is sum of total prime numbers");
	}

	public static boolean isprime(int number) {
		if (number == 0 || number == 1) {
			return false;
		}
		for (int i = 2; i < number / 2; i++) {
			if (number % i == 0) {
				return false;
			}
		}
		return true;
	}
}

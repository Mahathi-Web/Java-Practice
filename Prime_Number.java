package Number;

import java.util.Scanner;

public class Prime_Number {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Enter a number");
		int num = sc.nextInt();
		if (isPrimeNum(num)) {
			System.out.println(num + " is a Prime Number");
		} else {
			System.out.println(num + " is not a Prime Number");

		}
	}

	public static boolean isPrimeNum(int num) {
		if(num==0||num==1)
			return false;
		for(int i=2;i<num/2;i++ ) {
			if(num%i==0) {
				return false;
			}
			
		}
		return true;
	}
}

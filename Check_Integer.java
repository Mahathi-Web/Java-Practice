package Number;

import java.util.Scanner;

public class Check_Integer {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Enter a character");
		char a = sc.next().charAt(0);
		if (a >= 'a' && a <= 'z' || a >= 'A' && a <= 'Z') {
			System.out.println(a + " is a Letter");
		} else if (a >= '0' && a <= '9') {
			System.out.println(a + " is a number");
		} else
			System.out.println(a + " is a Special Character");
	}
}

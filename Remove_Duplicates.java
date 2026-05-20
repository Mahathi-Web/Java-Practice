package String;

import java.util.Scanner;

public class Remove_Duplicates {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		System.out.println("Enter String");
		String str = sc.nextLine();
		String dup = "";
		for (int i = 0; i < str.length(); i++) {
			if (dup.indexOf(str.charAt(i)) == -1) {
				dup += str.charAt(i);
			}
		}
		System.out.println(dup);

	}
}

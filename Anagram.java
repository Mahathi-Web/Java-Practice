package String;

import java.util.Arrays;

public class Anagram {
	public static void main(String[] args) {
		String s1 = "Listen";
		String s2 = "Silent";
		s1 = s1.toLowerCase();
		s2 = s2.toLowerCase();
		char[] a = s1.toCharArray();
		Arrays.sort(a);
		char[] b = s2.toCharArray();
		Arrays.sort(b);

		if (s1.length() != s2.length()) {
			System.out.println("Not an anagram");
		} else {

			if (Arrays.equals(a, b)) {
				System.out.println("Anagram it is");
			} else {
				System.out.println("not an anagram");
			}
		}
	}
}

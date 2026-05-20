package String;

public class aaabbc {
	public static void main(String[] args) {
		String str = "aaaabbbcccc";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			int count = 1;
			while (i < str.length()-1 && str.charAt(i) == str.charAt(i + 1)) {
				count++;
				i++;
			}
			System.out.print(ch + "" + count);
		}
	}
}

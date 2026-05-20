package Search;

public class LinearSearch {
	public static void main(String[] args) {
		String[] girls = { "deepika", "heera", "mala" };
		String found = "heera";
		int search = table(girls, found);
		if (search != -1) {
			System.out.println(search + " table found");
		} else {
			System.out.println("no dinner");
		}
	}

	public static int table(String[] girls, String name) {
		for (int i = 0; i < girls.length; i++) {
			if (girls[i] .equals(name) ) {
				return i;
			}
		}
		return -1;
	}
}

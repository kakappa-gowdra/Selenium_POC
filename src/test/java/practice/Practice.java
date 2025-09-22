package practice;

public class Practice {

	public static void main(String[] args) {
		String name = "Kakappa";

		String reverse = "";
		for (int i = name.length() - 1; i >= 0; i--) {
			reverse = reverse + name.charAt(i);
		}
		boolean palindrome = name.equalsIgnoreCase(reverse);
		System.out.println(palindrome);
	}

}

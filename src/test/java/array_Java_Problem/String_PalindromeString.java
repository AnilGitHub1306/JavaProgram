package array_Java_Problem;

public class String_PalindromeString {

	public static void main(String[] args) {
		// 1st Approch
		String str = "madam";
		String reversed = new StringBuilder(str).reverse().toString();
		System.out.println(str.equals(reversed) ? "Palindrome" : "Not Palindrome");

		// 2nd Approch
		String str1 = "";

		for (int i = str.length() - 1; i >= 0; i--) {
			str1 = str1 + str.charAt(i);
		}
		
		if (str.equalsIgnoreCase(str1) == true) {
			System.out.println("String is palindrome");
		} else {
			System.out.println("String is not palindrome");
		}

		// 3rd Approch

		String newString = "abccba";
		boolean status = true; // assume palindrome

		for (int i = 0; i < newString.length() / 2; i++) {
			if (newString.charAt(i) != newString.charAt(newString.length() - 1 - i)) {
				status = false;
				break; // no need to check further
			}
		}

		if (status) {
			System.out.println("String is palindrome");
		} else {
			System.out.println("String is not palindrome");
		}

	}
}

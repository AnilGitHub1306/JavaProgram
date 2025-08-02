package array_Java_Problem;

public class String1_CountTheTotalNumberOfCharInString {

	public static void main(String[] args) {
		String str = "i am a good automation tester";
		int totalChars = str.replace(" ", "").length();  // spaces removed
		System.out.println("Total characters in the string (excluding spaces): " + totalChars);
	}
}
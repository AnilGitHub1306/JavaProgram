package array_Java_Problem;

import org.testng.annotations.Test;

public class String_ReverseTheStrings {
	
	@Test
	public static void main() {
		String x = "my name is ashitosh khurana";

		for (int i = x.length() - 1; i >= 0; i--) {
			System.out.print(x.charAt(i));
		}
	}
	
	
	
	@Test
	public static void main1() {
		String x = "my name is ashitosh khurana";
		String newString = "";
		
		for (int i = x.length() - 1; i >= 0; i--) {
			newString= newString.concat(Character.toString(x.charAt(i)));
		}
		System.out.println(newString);
	}
}

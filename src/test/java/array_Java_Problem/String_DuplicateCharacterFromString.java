package array_Java_Problem;

import java.util.HashSet;
import java.util.Set;

import org.testng.annotations.Test;

import com.google.common.annotations.VisibleForTesting;

public class String_DuplicateCharacterFromString {

	@Test
	public static void main() {

		// Method1
		String str = "abcdabcdabcdefg";

		Set<Character> chardata = new HashSet<>();
		Set<Character> chardata1 = new HashSet<>();

		for (int i = 0; i <= str.length() - 1; i++) {
			if (chardata.add(str.charAt(i)) == false) {
				chardata1.add(str.charAt(i));
			}
		}
		System.out.println("Duplicate character as : " + chardata1);
	}
	// ----------------------------------------------------------------

	@Test
	public void main1() {
		// Method2
		String str1 = "abcdabcdabcdefg";
		Set<Character> charData = new HashSet<>();

		for (int i = 0; i <= str1.length() - 1; i++) {
			for (int j = i + 1; j <= str1.length() - 1; j++) {
				if (str1.charAt(i) == str1.charAt(j)) {
					charData.add(str1.charAt(i));
				}
			}
		}
		System.out.println("Duplicate character as : " + charData);
	}
}

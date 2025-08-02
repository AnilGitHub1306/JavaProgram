package numbers_Java_Programs;

public class Number_CheckWhetherTheCharacterIsVowelOrConsonant {
    public static void main(String[] args) {
        char ch = 'r';

        // Check if it is an alphabet
        if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) 
        {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') 
            {
                System.out.println("Vowel");
            } 
            else 
            {
                System.out.println("Consonant");
            }
        } else {
            System.out.println("Not an alphabet");
        }
    }
}
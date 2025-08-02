package array_Java_Problem;
import java.util.Arrays;

import org.testng.annotations.Test;

public class String_checkWhetherStingsAreAnagramsOrNot {

	@Test
	 public static void anargamString1() {
	        String str1 = "listen";
	        String str2 = "silent";
	        char[] arr1 = str1.toCharArray();
	        char[] arr2 = str2.toCharArray();
	        Arrays.sort(arr1);
	        Arrays.sort(arr2);
	             
	        if(Arrays.equals(arr1, arr2)==true)
	        {
	        	System.out.println("Both strings are Anagrams");
	        }
	        else
	        {
	        	System.out.println("Strings are not Anagrams");
	        }
	 } 
	
	
	@Test
	public void anargamString2()
	{
		String str1 = "abcdegf";
        String str2 = "fgedcba";
        
        StringBuffer buf1 =new StringBuffer("");
        
        for(char ch='a'; ch<='z'; ch++)
        {
        	 for(int i=0; i<=str1.length()-1; i++)
             {
             	if(ch==str1.charAt(i))
             	{
             		buf1.append(str1.charAt(i));
             	}
             }	
        }
        
        StringBuffer buf2 =new StringBuffer("");
        
        for(char ch='a'; ch<='z'; ch++)
        {
        	 for(int i=0; i<=str1.length()-1; i++)
             {
             	if(ch==str1.charAt(i))
             	{
             		buf2.append(str1.charAt(i));
             	}
             }	
        }
        System.out.println(buf1);
        System.out.println(buf2);
        if(buf1.toString().equalsIgnoreCase(buf2.toString()))
        {
        	System.out.println("Strings are anargam");
        }
        else
        {System.out.println("Not anargam");}
	}
	
	
	
	
	
}

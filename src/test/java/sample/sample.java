package sample;

import java.util.HashMap;
import java.util.HashSet;

import org.testng.annotations.Test;

public class sample {

	@Test
	public static void duplicateCharFromString() {
		String str = "abcdab";
		HashSet<Character> data = new HashSet<>();
		HashSet<Character> data1 = new HashSet<>();

		for (int i = 0; i <= str.length() - 1; i++) {
			if (data.add(str.charAt(i)) == false) {
				data1.add(str.charAt(i));
			}
		}
		System.out.println(data1);
	}

	@Test
	public static void duplicateCharFromArray() {
		char[] arr = { 'a', 'b', 'c', 'd', 'a', 'b' };
		HashSet<Character> data = new HashSet<>();
		HashSet<Character> data1 = new HashSet<>();

		for (int i = 0; i <= arr.length - 1; i++) {
			if (data.add(arr[i]) == false) {
				data1.add(arr[i]);
			}
		}
		System.out.println(data1);
	}

	@Test
	public static void removeDuplicateCharFromString() {
		String str = "abcdab";
		HashSet<Character> data = new HashSet<>();

		for (int i = 0; i <= str.length() - 1; i++) {
			data.add(str.charAt(i));
		}

		System.out.println(data);
	}

	@Test
	public static void removeDuplicateCharFromArray() {
		char[] arr = { 'a', 'b', 'c', 'd', 'a', 'b' };
		HashSet<Character> data = new HashSet<>();

		for (int i = 0; i <= arr.length - 1; i++) {
			data.add(arr[i]);
		}

		System.out.println(data);
	}
	
	@Test
	public static void frequencyOfCharFromString() {
		String str = "abcdab";
		HashMap<Character, Integer> data = new HashMap<>();

		int count=0;
		
		for(int i=0; i<=str.length()-1; i++)
		{
			for(int j=0; j<=str.length()-1; j++)
			{
				if(str.charAt(i)==str.charAt(j)) 
				{
					count++;
				}
				
			}
			
			data.put(str.charAt(i), count);
			count=0;
		}
		
		System.out.println(data);
	}
	
	@Test
	public static void frequencyOfCharFromArray() {
		char[] arr = {'a', 'b', 'c', 'd', 'a', 'b'};
		HashMap<Character, Integer> data = new HashMap<>();

		int count=0;
		
		for(int i=0; i<=arr.length-1; i++)
		{
			for(int j=0; j<=arr.length-1; j++)
			{
				if(arr[i]==arr[j]) 
				{
					count++;
				}
				
			}
			
			data.put(arr[i], count);
			count=0;
		}
		
		System.out.println(data);
	}
	
	@Test
	public static void frequencyOfWordFromString() {
		String str ="google can make a google";
		String[] arr = str.split(" ");
		
		HashMap<String, Integer> data = new HashMap<>();

		int count=0;
		
		for(int i=0; i<=arr.length-1; i++)
		{
			for(int j=0; j<=arr.length-1; j++)
			{
				if(arr[i].equals(arr[j])) 
				{
					count++;
				}
				
			}
			
			data.put(arr[i], count);
			count=0;
		}
		
		System.out.println(data);
	}
	
	@Test
	public static void frequencyOfWordFromArray() {

		String[] arr = {"google", "can", "make", "a", "google"};
		
		HashMap<String, Integer> data = new HashMap<>();

		int count=0;
		
		for(int i=0; i<=arr.length-1; i++)
		{
			for(int j=0; j<=arr.length-1; j++)
			{
				if(arr[i].equals(arr[j])) 
				{
					count++;
				}	
			}
			
			data.put(arr[i], count);
			count=0;
		}
		
		System.out.println(data);
	}
}

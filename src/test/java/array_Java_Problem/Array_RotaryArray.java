package array_Java_Problem;

import org.testng.annotations.Test;

public class Array_RotaryArray {

	
	@Test
	public static void rotatArrayClockwise()
	{
		int[] arr = {1,2,3,4,5,6,7};
		int steps =2;
		
		for (int i = 1; i <= steps; i++) 
		{
			for (int j=arr.length-1; j>0; j--) 
			{
				int temp = arr[j];			
				arr[j] = arr[j - 1];		
				arr[j - 1] = temp;			
			}
		}
		for(int ele:arr)
		{System.out.print(ele);}	//6712345
	}
	
	@Test
	public static void rotatArrayAntiClockwise()
	{
		int[] arr = {1,2,3,4,5,6,7};
		int steps =2;
		int totalArrayElement=7;
		
		for (int i = 1; i <= totalArrayElement-steps; i++) 
		{
			for (int j=arr.length-1; j>0; j--) 
			{
				int temp = arr[j];
				arr[j] = arr[j - 1];
				arr[j - 1] = temp;
			}
		}
		for(int ele:arr)
		{System.out.print(ele);}	//3456712
	}
	
	@Test
	public static void rotatArrayAntiClockwise2()
	{
		int[] arr = {1,2,3,4,5,6,7};
		int steps =2;
		
		for (int i = 1; i <= steps; i++) 
		{
			for (int j=0; j<=arr.length-2; j++)  //because 2nd last to be compared with last
			{
				int temp = arr[j];			
				arr[j] = arr[j+1];		
				arr[j+1] = temp;			
			}
		}
		for(int ele:arr)
		{System.out.print(ele);}	//6712345
	}
	
	
}


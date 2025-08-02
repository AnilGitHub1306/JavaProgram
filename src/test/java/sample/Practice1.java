package sample;

import java.util.HashMap;

import org.testng.annotations.Test;

public class Practice1 {
	@Test
	public void printFromZeroTo100() {
		for (int i = 0; i <= 100; i++) {
			System.out.println(i);
		}
	}

	@Test
	public void printFromZeroTo100IncreaseByOrder2() {
		for (int i = 0; i <= 100; i = i + 2) {
			System.out.println(i);
		}
	}

	@Test
	public void printOvelAndConsonentAToZ() {
		for (char ch = 'a'; ch <= 'z'; ch++) {
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				System.out.println("ovel : " + ch);
			} else {
				System.out.println("Consonant : " + ch);
			}

		}
	}

	@Test
	public void argestOf4Number() {
		int[] arr = { 9, 5, 8, 1 };
		int max = 0;
		for (int a = 0; a < arr.length; a++) {
			if (max <= arr[a]) {
				max = arr[a];
			}
		}
		System.out.println(max);
	}

	@Test
	public void lcm() {
		int a = 5;
		int b = 6;

		for (int i = 1; i <= a * b; i++) {
			if (i % a == 0 && i % b == 0) {
				System.out.println(i);
				break;
			}
		}
	}

	@Test
	public void hcf() {
		int a = 17;
		int b = 34;

		for (int i = a * b; i >= 2; i--) {
			if (a % i == 0 && b % i == 0) {
				System.out.println(i);
				break;
			}
		}
	}

	@Test
	public void palindromNumber() {
		int number = 151;
		int temp = number;
		int rem = 0;
		int rev = 0;

		while (number > 0) {
			rem = number % 10;
			number = number / 10;
			rev = rev * 10 + rem;
		}
		if (temp == rev) {
			System.out.println(temp + " is palindrom number");
		} else {
			System.out.println(temp + " is not a palindrom number");
		}

	}

	@Test
	public void numberSwap() {
		int a = 1;
		int b = 2;
		a = a + b; // 3
		b = a - b; // 1
		a = a - b; //

		System.out.println(a + ", " + b);

		int x = 1; // 1
		int y = 2; // 2
		int z = x + y; // 3

		x = z - x; // 2;
		y = z - y;
		System.out.println(x + ", " + y);

	}

	@Test
	public void arrayInAscendingOrder() {
		int[] a = { 5, 6, 3, 4, 9, 7, 1, 6, 9 };

		int temp = 0;

		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] > a[j]) {
					temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
		}
		for (int i1 = 0; i1 < a.length; i1++) {
			System.out.print(a[i1] + " ");
		}
	}

	@Test
	public void arrayInDescendingOrder() {
		int[] a = { 5, 6, 3, 4, 9, 7, 1, 6, 9 };

		int temp = 0;

		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] < a[j]) {
					temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
		}
		for (int i1 = 0; i1 < a.length; i1++) {
			System.out.print(a[i1] + " ");
		}
	}

	@Test
	public void duplicateElement() {
		int[] a = { 5, 6, 3, 4, 9, 7, 1, 6, 9 };

		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] == a[j]) {
					System.out.println(a[i]);
					break;
				}
			}
		}
	}

	@Test
	public void duplicateElementWithDuplicateValue() {
		int[] a = { 1,2,3,4,5,6,7,8,9,1,2,3,1,2,3 };

		HashMap<Integer, Integer> map = new HashMap<>();
		
		for (int i = 0; i < a.length; i++) 
		{
			int temp=0;
			
			for (int j = 0; j < a.length; j++) 
			{
				if (a[i] == a[j]) 
				{
					temp++;
				}
			}
			System.out.println(a[i]+":"+temp);
			map.put(a[i], temp);		
		}
		System.out.println(map);
	}

}

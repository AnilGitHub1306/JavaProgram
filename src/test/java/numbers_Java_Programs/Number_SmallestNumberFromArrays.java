package numbers_Java_Programs;

public class Number_SmallestNumberFromArrays {

	public static void main(String[] args) {

		// Method1
		int a[] = { 45, 35, 55, 25, 65, 15, 75, -5 };

		int smallest = a[0];

		for (int i = 0; i < a.length; i++) {
			if (a[i] < smallest) {
				smallest = a[i];
			}
		}
		System.out.println(smallest);

		// Method2
		int b[] = { 45, 35, 55, 25, 65, 15, 75, -5 };

		int temp = 0;

		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (b[i] > b[j]) {
					temp = b[i];
					b[i] = b[j];
					b[j] = temp;
				}
			}

		}

		System.out.println(b[0]);
	}
}

package numbers_Java_Programs;

public class Number_amstrongNumberBetween0to100 {
	
    public static void main(String[] args) 
    {
        for (int num = 1; num <= 999; num++) 
        {
            int temp = num;
            int sum = 0;
            while (temp > 0) 
            {
                int rem = temp % 10;
                sum = rem * rem * rem + sum; // cube of digit
                temp = temp /  10;
            }
            if (num == sum) {
                System.out.println(num);
            }
        }
    }
}

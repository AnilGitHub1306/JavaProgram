package conditional_Statement;

public class continueStatement {

	public static void main(String[] args) {
		
		//The continue statement skips the current iteration of a loop and jumps to the next one.
		for (int i=1; i<=10; i++)
		{
			if(i==5)
			{
				continue;
			}
			System.out.println(i);
		}
	}
}

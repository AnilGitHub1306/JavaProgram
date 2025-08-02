package conditional_Statement;

public class break_Statement {

	  public static void main(String[] args) {
		  
		  //The break statement is used to exit a loop or switch statement immediately, even if the condition is still true
		  
	        for (int i = 1; i <= 10; i++) {
	            if (i == 5) {
	                break; // exit the loop when i is 5
	            }
	            System.out.println(i);
	        }
	    }
}

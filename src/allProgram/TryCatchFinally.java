package allProgram;

public class TryCatchFinally {
	public static void main(String[] args) {
		

		try {
			int a=0;
			int b=1;
			int c=b/a;
			System.out.println("No issue");
		}
		catch(Exception e) {
			System.out.println("Catch block is added");
		}
		finally
		{
			System.out.println("This block will execute");
		}
	}

}

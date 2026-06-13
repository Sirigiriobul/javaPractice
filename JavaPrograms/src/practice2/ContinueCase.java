package practice2;

public class ContinueCase {
	public static void main(String[]args) {
		
		int a=1;
		int b=7;
		
		for(int i=1;i<b;i++) {
			System.out.println(i);
			if(i==3) {
				System.out.println("program continue "+i);
				break;
			}
		}
	}

}

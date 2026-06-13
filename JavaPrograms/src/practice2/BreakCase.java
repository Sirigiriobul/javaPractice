package practice2;

public class BreakCase {
	public static void main(String[]args) {
		int a=1;
		int b=5;
		
		for(int i=1;i<b;i++) {
			System.out.println(i);
			if(i==3) {
				System.out.println("program is stopped"+i);
				break;
			}
		}
	}

}

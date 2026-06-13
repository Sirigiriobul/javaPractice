package june0506;

public class SecondHighest {
	public static void main(String[] args) {
		int[] abc= {1,3,6,8,9,34};
		int max=Integer.MAX_VALUE;
		int secondMax=Integer.MAX_VALUE;
		
		for(int num:abc) {
			if(num<max) {
				secondMax=max;
				max=num;
			}
			else if(num<secondMax&&num!=max) {
				secondMax=num;
				
			}
		}
		System.out.println(secondMax);

	}

}


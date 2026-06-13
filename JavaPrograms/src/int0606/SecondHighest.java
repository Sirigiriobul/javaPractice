package int0606;

public class SecondHighest {
	public static void main(String[] args) {
		int [] abc= {1,2,3,4,5};
		int max=Integer.MAX_VALUE;
		int secondMax=Integer.MAX_VALUE;
		
		for(int maxNumber:abc) {
			if(maxNumber<max) {
				secondMax=max;
				max=maxNumber;
			}
			else if(maxNumber<secondMax&&maxNumber!=secondMax) {
				secondMax=maxNumber;
				
			}
		}
		System.out.println(secondMax);

	}

}

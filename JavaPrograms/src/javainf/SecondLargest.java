package javainf;

public class SecondLargest {
	public static void main (String[]args) {
		int[] num= {1,2,3,4,5};
		int max=Integer.MAX_VALUE;
		int secondMax=Integer.MAX_VALUE;
		
		for(Integer numbers:num) {
			if(numbers<max) {
				secondMax=max;
				max=numbers;
			}
			else if (numbers<secondMax&&numbers!=secondMax){
				secondMax=numbers;
						
			}
			
		}
		System.out.println(secondMax);
	}

}

package javainf;

public class MaximumInteger {
	public static void main(String[] args) {
		int[] numbers= {1,2,3,4,5};
		int maximum=numbers[0];
		
		for(int i=1;i<numbers.length;i++) {
			if(numbers[i]>maximum) {
				maximum=numbers[i];
			}
		}
		System.out.println(maximum);
	}

}

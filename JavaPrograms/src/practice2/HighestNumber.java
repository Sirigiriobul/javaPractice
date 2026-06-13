package practice2;

public class HighestNumber {
	public static void main(String[]args) {
		
		int[] num= {1,2,3,4,5,6};
		int high=num[0];
		
		for(int i=0;i<num.length;i++) {
			if(num[i]<high) {
				high=num[i];
				
			}
		}
		System.out.println(high);

	}

}

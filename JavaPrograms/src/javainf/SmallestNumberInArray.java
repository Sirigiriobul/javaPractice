package javainf;

public class SmallestNumberInArray {
	public static void main (String[]args) {
		int[] num= {11,2,3,4,5};
		int min=num[0];
		
		for(int i=1;i<num.length;i++) {
			if(num[i]<min) {
				min=num[i];
			}
		}
		System.out.println(min);
		
	}

}

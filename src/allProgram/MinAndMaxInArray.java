package allProgram;

public class MinAndMaxInArray {
	public static void main (String []args) {
		
		int a[]= {1,2,5,4,5};
		int max=a[0];
		
		for (int i=1;i<a.length;i++) {
		if (a[i]>max) {
			max=a[i];		
		}	
		}
		System.out.println(max);

	}

}

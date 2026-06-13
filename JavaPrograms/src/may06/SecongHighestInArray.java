package may06;

public class SecongHighestInArray {
public static void main(String[] args) {
	int[] arr= {1,2,3,5,6,7};
	int max=Integer.MAX_VALUE;
	int secondMax=Integer.MAX_VALUE;
	
	for(int i=0;i<arr.length;i++) {
		if(arr[i]!=max && arr[i]>secondMax) {
			secondMax=arr[i];
			
		}
	}
	System.out.println(secondMax);
	
}
}

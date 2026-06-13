package may06;

public class DuplicatesInArray {
	public static void main(String[] args) {
		
	int[] data1= {1,1,2,3,4,5,76,76};
	
	for(int i=0;i<data1.length;i++) {
		for(int j=i+1;j<data1.length;j++) {
			if(data1[i]==data1[j]) {
		System.out.println("duplicate "+data1[i]);
			}
		}
	}

}
}
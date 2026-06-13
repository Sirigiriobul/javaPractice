package may06;

public class SecondHighestInArray {
	public static void main(String[]args) {
	
		
		String stringValue="name obul and from hyd";
		String[] name=stringValue.split(" ");
		String largest="";
		String secondLargest="";
		
		for(String name1:name) {
			if(name1.length()>largest.length()) {
				secondLargest=largest;
				largest=name1;
				
			}
			else if(name1.length()>secondLargest.length()&&!name1.equals(largest)) {
				secondLargest=name1;
			}
		}
		System.out.println(secondLargest);
		
	}
		
	

}

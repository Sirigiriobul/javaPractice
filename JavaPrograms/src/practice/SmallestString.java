package practice;

public class SmallestString {
	public static void main(String[] args) {
		
		String abc="I am an automation Engineer";
		String[] abcd=abc.split(" ");
		String min=abcd[0];
		
		for(String arr:abcd) {
			if(arr.length()<min.length()) {
				min=arr;
				
			}
		}
		System.out.println(min);
	}

}

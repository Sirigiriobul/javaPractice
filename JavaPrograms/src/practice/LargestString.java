package practice;

public class LargestString {

	public static void main(String[] args) {
		String abc="I am an automation Test Engineer";
		String[] abcd=abc.split(" ");
		String max="";
		
		for(String arr:abcd) {
			if(arr.length()>max.length()) {
				max=arr;
				
			}
		}			System.out.println(max);

	}
}

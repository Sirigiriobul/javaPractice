package practice;

public class StringPractice {
	public static void main(String[] args) {
		String abc="abcd";
		String abcd="1234";
		
		String result="";
		
		for(int i=0;i<abc.length();i++) {
		result=result+abc.charAt(i)+abcd.charAt(i);
		
		}
		System.out.println(result);
	}
	

}

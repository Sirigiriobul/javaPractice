package practice;

public class ReverseString {
	public static void main(String[]args) {
		
		String abc="MADAM";
		String rev="";
		int len=abc.length();
		
		
		for(int i=len-1;i>=0;i--) {  
			rev=rev+abc.charAt(i);
		}
		System.out.println(rev);
		
		if(abc.equals(rev)) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("Not a palindrome");
		}	}

}

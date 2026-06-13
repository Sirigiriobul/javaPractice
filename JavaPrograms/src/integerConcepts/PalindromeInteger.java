package integerConcepts;

public class PalindromeInteger {
	public static void main(String[] args) {
		int a=121;
		int rev=0;
		int palin=a;
		
		while(a>0) {
			int rem=a%10;
			rev=rev*10+rem;
			a=a/10;
		}
		System.out.println(rev);
		
		if(palin==rev) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("Not a palindrome");
		}
	}

}

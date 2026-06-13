package int0606;

public class ReverseNumber {
	public static void main(String[] args) {
		int num=121;
		int rev=0;
		int palin=num;
		while(num>0) {
			int rem=num%10;
			rev=rev*10+rem;
			num=num/10;
			
		}
		System.out.println(rev);
		
		if(rev==palin) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("Not a palindrome");
		}
	}

}

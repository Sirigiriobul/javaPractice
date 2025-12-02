package allProgram;

public class ReverseANumber {
	public static void main(String[] args) {
		int a=121;
		int rev=0;
		int palin=a;
		
		while(a>0) {
			int rem=a%10;  //10)121(12
			rev=rev*10+rem;  //12
			a=a/10;    //12
			}
		System.out.println(rev);

		if(palin==rev) {
			System.out.println("Palindrome");
		}
		
	}

}

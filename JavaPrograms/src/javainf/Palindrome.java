package javainf;

public class Palindrome {
public static void main (String[]args) {
	int num=121;
	int rev=0;
	int palin=num;
	
	while(num>0) {
		int remainder=num%10;
		rev=rev*10+remainder;
		num=num/10;
		
	}
	System.out.println("The Palindrome is"+rev);
	if(palin==rev) {
		System.out.println("The given is number is palindrome");
	}
	else {
		System.out.println("The given number is not palindrome");
	}
}
}

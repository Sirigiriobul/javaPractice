package may11;

public class PalindromString {
	public static void main(String[] args) {
		
		String name="MADAM";
		String revname="";
		int len=name.length();
		
		String palin=name;
		
		for(int i=len-1;i>=0;i--) {
			revname=revname+name.charAt(i);
		}
		if(name.equals(palin)) {
		System.out.println("palindrome "+revname);
		
		}
	
	}

}

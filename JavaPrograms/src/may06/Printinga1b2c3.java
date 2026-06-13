package may06;

public class Printinga1b2c3 {
	public static void main(String[] args) {
		String a="123";
		String b ="abc";
		
		String result="";
		
for(int i=0;i<a.length();i++) {
	result=result+a.charAt(i)+b.charAt(i);
}
System.out.println(result);
		}
		
	}


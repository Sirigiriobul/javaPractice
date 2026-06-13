package may11;

public class Stringa1b2c3d4 {
	public static void main(String[] args) {
		String name="abcd";
		String intChar="1234";
		
		String result="";
		
		for(int i=0;i<name.length();i++) {
			result=result+name.charAt(i)+intChar.charAt(i);
		}
		System.out.println(result);
		
		
	}

}

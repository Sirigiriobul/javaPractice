package may06;

public class DuplicatesInString {
	public static void main(String[] args) {

	String abc="aabbccd";
	
	for(int i=0;i<abc.length();i++) {
		for(int j=i+1;j<abc.length();j++) {
			if(abc.charAt(i)==abc.charAt(j)) {
				System.out.println(abc.charAt(i)+"duplicate");

				break;
			}

		}

	}

	
}

}
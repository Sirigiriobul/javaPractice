package may11;

public class LargestString {

	public static void main(String[] args) {
		String name="I am obul";
		String[] words=name.split(" ");
		String largest="";
		
		for(String word:words) {
			if(word.length()>largest.length()) {
				largest=word;
				
			}
		}
		System.out.println(largest);
	}
	}


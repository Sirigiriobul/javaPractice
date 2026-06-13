package practice;

public class LongestWord {
	public static void main(String[] args) {
		
		String name="I am the Automation Test Engineer";
		String[] split=name.split(" ");
		String largest="";
		
		for(String word:split) {
			if(word.length()>split.length) {
				largest=word;
			}	
		}
		System.out.println(largest);
	}

}

package may11;

public class DuplicatesInString {
	
	public static void main(String[] args) {
		String characters="abcdqwersdac";
		String[] character=characters.split("");
		
		for (int i=0;i<character.length;i++) {
			for(int j=i+1;j<character.length;j++) {
				if(character[i].equals(character[j])) {
					System.out.println(character[i]);
				}
			}
			}
		}
		
	

}

package may11;

public class PrintVowels {
	public static void main(String[] args) {
		
		String name= "rasrdykjbyrhtdfugj";
		
		String vowels=name.replaceAll("[^0-9,aeiou]","");
		System.out.println(vowels);
	}

}

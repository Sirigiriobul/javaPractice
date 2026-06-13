package javainf;

public class PrintingOnlyIntegers {
	public static void main(String[] args) {
		String abc= "1246578hkhjhxtfghj";
		String abc1=abc.replaceAll("[^0-9]", "");
			
		System.out.println(abc1);
	}

}

package practice;

public class DuplicateCharcters {
	public static void main(String[] args) {
		String name="jabfkwebfjewf jksebkfj neknsfj";
		int len=name.length();
		
		for(int i=0;i<len;i++) {
			for(int j=i+1;j<len;j++) {
				if(name.charAt(i)==name.charAt(j)){
					System.out.println(name.charAt(j));
					break;
				}
			}
		}
		
	}

}

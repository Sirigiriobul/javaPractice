package allProgram;

public class ReverseString {
	public static void main(String[] args) {
		String name="obul";
		String revName="";
		
		int len=name.length();
		
		for(int i=len-1;i>=0;i--) 
		{
			revName=revName+name.charAt(i);
		}
		System.out.println(revName);
	}
	
	


}

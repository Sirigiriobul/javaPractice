package practice2;

public class SuperKeyword extends ThisKeyword{
	
	public static void main(String[] args) {
		SuperKeyword sk=new SuperKeyword();
		sk.m3();
		
	}
	void m3() {
		int a=100;
		 a=super.a;
		
		 System.out.println(a);
		
	}

}

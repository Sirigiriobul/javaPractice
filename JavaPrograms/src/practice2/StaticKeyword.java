package practice2;

public class StaticKeyword {
	public static void main(String[] args) {
//		StaticKeyword sk=new StaticKeyword();
//		sk.m2();
		m1();
	}
	static void m1() 
	{
		int a=1;
		int b=2;
		System.out.println(a+b);
		
	}
	
	void m2() {
		System.out.println("Not static");
	}

}

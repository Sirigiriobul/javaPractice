package june0506;

public class SuperKeyword extends ThisKeyword{
	public static void main(String[] args) {
		SuperKeyword sk=new SuperKeyword();
		sk.m2();

	}

	void m2() {
		int a=1000;
		System.out.println(super.a);
		super.m1();
		
	}
}

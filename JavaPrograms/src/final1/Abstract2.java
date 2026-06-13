package final1;

public class Abstract2 extends Abstract1 {

	void m2() {
		System.out.println("m2");
	}
	public static void main(String[] args) {
		Abstract1 ab=new Abstract2();
		ab.m1();
	}
	
}

package june0506;

public class AbstractionClass2 extends Abstraction0506{
	void m2() {
		System.out.println("m2 is added");
	}
	public static void main(String[] args) {
		Abstraction0506 ac2=new AbstractionClass2();
		ac2.m1();
		AbstractionClass2 ac21 = new AbstractionClass2();
		ac21.m2();
		ac21.m1();
		
	}

}

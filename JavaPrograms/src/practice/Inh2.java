package practice;

public class Inh2 extends Inh1{
	public static void main(String[] args) {
		Inh2 ih=new Inh2();
		ih.m1();
		ih.m1(10);
		
		ih.m1();
		
		
	}
	@Override
	public void m1() {
		System.out.println("m1 is executed in child class");
	}
	
	public Inh2() {
		System.out.println("default constructor");
	}

}

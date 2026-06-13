package june0506;

public class MethodOverRiding extends ThisKeyword{
	public static void main(String[] args) {
		MethodOverRiding mo=new MethodOverRiding();
		mo.m1();
		
	}
	@Override
	void m1() {
	System.out.println("over rided method");
}
}

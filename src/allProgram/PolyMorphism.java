package allProgram;

public class PolyMorphism {
	
	void m1(int a, int b) {
		System.out.println("A and B are added");
	}
	void m1(String a, String b) {
		
		System.out.println("A and B are added in String"+a+""+b);
	
	}
	public static void main(String[] args) {
		PolyMorphism pol=new PolyMorphism();
	pol.m1(1, 2);
	pol.m1("obul","sravan");
		
		
	}
}

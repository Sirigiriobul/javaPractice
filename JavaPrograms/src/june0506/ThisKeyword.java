package june0506;

public class ThisKeyword {
	int a=10;
	
	public static void main(String[] args) {
		ThisKeyword tk=new ThisKeyword();
		tk.m1();
	}
	void m1() {
		int a=100;
		System.out.println(	this.a=a);	
		}

}

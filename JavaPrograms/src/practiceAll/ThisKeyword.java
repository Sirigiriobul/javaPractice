package practiceAll;

public class ThisKeyword {
	int a=10;
	
	public static void main(String[] args) {
		ThisKeyword tk=new ThisKeyword();
		tk.m1();
		
	}
	void m1() {
		int b=this.a;
		System.out.println(b);
	}

}

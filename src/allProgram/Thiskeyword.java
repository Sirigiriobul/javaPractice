package allProgram;

public class Thiskeyword extends SuperKeyword{
	
	String colour="Black";
	void display() {
		System.out.println(super.colour);

	}
	
	public static void main(String[] args) {
		Thiskeyword tk= new Thiskeyword();	
tk.display();
	}
	

}
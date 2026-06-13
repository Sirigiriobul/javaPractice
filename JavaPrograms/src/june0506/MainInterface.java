package june0506;

public class MainInterface implements InterfaceClass, InterfaceClass2{
	 @Override
	    public void m1() {
	        System.out.println("m1");
	    }

	    @Override
	    public void m2() {
	        System.out.println("m2");
	    }

	    public static void main(String[] args) {

	        MainInterface obj = new MainInterface();

	        obj.m1();
	        obj.m2();

	
	}

}

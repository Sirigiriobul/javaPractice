package allProgram;

public class Basics {

public static void main (String[]args) {		

String name ="LiveTech";
String name1 ="livetech";
System.out.println(name);

int length=name.length();
System.out.println(length);

System.out.println(name.toUpperCase());
System.out.println(name.toLowerCase());

if (name.equalsIgnoreCase(name1)) {
	System.out.println("True");
}
else
{
	System.out.println("False");}



//Reverse a Number
int z=123;
int rev=0;

while(z>0)
{
	int rem=z%10;
	rev=rev*10+rem;
	z=z/10;
	
	}
System.out.println(rev);


//Reverse a String
String eName="Rahul";
String revString="";

int len=eName.length();

for (int i=len-1;i>=0;i--) {
	
	revString=revString+eName.charAt(i);
}
System.out.println(revString);
}

}



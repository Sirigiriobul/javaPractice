package integerConcepts;

public class SecondMax {
	public static void main(String[] args) {
		int[] abc= {1,2,3,4,5};
		int max=abc[0];  //1 
		int secMax=abc[0];  //1
		for (int i=1;i<abc.length;i++) {   //1;1<5;i++
			
			if(abc[i]>max) {
				secMax=max;
				max=abc[i];
			}
			else if(abc[i]>secMax&&abc[i]!=secMax)
{
				secMax=abc[i];
				
	}	
			}
		System.out.println(secMax);
		
		
		
	}

}

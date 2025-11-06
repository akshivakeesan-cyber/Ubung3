package p2;

public class P2_main {

	public static void main (String[]args) {
		
		int a = 50, b = 50, c = 100, d = 0; 
		
		
		//Bedingung1 = (a == b);
		//Bedingung2 = ((a == b) || (a == c));
		//Bedingung3 = ((a = a+b) >= c);
		//Bedingung4 = ((a+b+c)>=100);
		
		if (a == b )
		{
			d = d+1; // d++
		}
		
		if ((a == b) || (a == c))
		{
			d = d+1;
		}
		
		if ((a+b) >= c)
		{
			d = d+1;
		}
		
		if((a+b+c)>=100)
		{d = d+1;
			
		}
		
		else {
			d = 0;
		}
		
		System.out.println(d);
	}	
	
}

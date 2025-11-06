package p1;

public class P1_main {

	public static void main (String[]args) {
		
		int wuerfel = 1; 
		
		if (( wuerfel == 1) || wuerfel == 4 )
			
		{
			System.out.println("gewonnen");
		}
		else if (wuerfel == 2 )
		{
		    System.out.println("verloren");	
		}
		else if (wuerfel == 5 )
		{
		    System.out.println("unentschieden");	
		}
		

	
	else 
	{
		  System.out.println("Die Lage ist unklar");
	}
	
	
}
}

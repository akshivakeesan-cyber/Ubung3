package p2neu;

public class p2_main_neu {

		public static void main (String[]args) {
			
			int a = 50, b = 50, c = 100, d = 0; 
			
			
			boolean Bedingung1 = (a == b);
		    boolean Bedingung2 = ((a == b) || (a == c));
			boolean Bedingung3 = ((a = a+b) >= c);
			boolean Bedingung4 = ((a+b+c)>=100);
			
			if (Bedingung1 )
			{
				d = d+1; // d++
			}
			
			if (Bedingung2)
			{
				d = d+1;
			}
			
			if (Bedingung3)
			{
				d = d+1;
			}
			
			if(Bedingung4)
			{d = d+1;
				
			}
			
			else {
				d = 0;
			}
			
			System.out.println(d);
		}	
		
	}

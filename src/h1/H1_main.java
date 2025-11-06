package h1;

public class H1_main {

	public static void main(String[] args) {

	double guthaben = 42.5 , monEingang = 32.2; 
	int rating = -3; 
	boolean warnhinweis = true; boolean negativ = false ;  
	
	
	if (guthaben < 0) {
		negativ = true;
	}
	else {
		negativ = false;
	}
	
	
	
	if (guthaben > 0) {
		rating = rating + 3; 
	}
	else if (guthaben == 0) {
		rating = rating + 2;
	}
	else if(guthaben < 0 && monEingang >= Math.abs(guthaben)) {
		rating = rating + 1; 
		
	}
	else if(guthaben < 0 && monEingang < Math.abs(guthaben)) {
		rating = rating - 1;
	}
	
	
	
	if(guthaben < 0 && monEingang < Math.abs(guthaben) && rating < 0)
	{
		warnhinweis = true;
		
	}else { warnhinweis = false;}
	
	System.out.println("Negativ: " + negativ);      
	System.out.println("Neues Rating: " + rating);   
	System.out.println("Warnhinweis: " + warnhinweis); 
}
}

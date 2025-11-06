package h3;

public class H3_main {
	
	public static void main (String[]args) {
		
		int max = 10; int fix = 5; int wartend = 20; boolean istVoll;
		
	int frei = max - fix; 
	int nachruecker = 0; 
		
		if (fix > 0 && wartend > 0) {
			
			nachruecker = Math.min(frei, wartend);
		}
		
	
	fix = fix + nachruecker; 
	wartend = wartend - nachruecker; 
		
	if (fix == max) {
			istVoll = true; 
			
		}
		else { istVoll = false;}
		
		
	System.out.println("fix:"+ fix + " und wartende Menschen:" + wartend + " ist es voll:" + istVoll);
}
}

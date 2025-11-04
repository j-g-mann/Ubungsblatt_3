package h3;

public class H3_main {
	public static void main(String[]arg){
		int max = 5, fix = 2, wartend = 3;
		boolean istVoll = false;
		if (fix < max && wartend > 0) {
			if (max - fix > wartend) {
				fix = fix + wartend;
				wartend = 0;
				if (fix == max) {
					istVoll = true;
				}	
			}
			else {
				wartend = wartend - (max - fix);				
				fix = max;
				istVoll = true;
			}
		}
		System.out.println("max = " + max);
		System.out.println("fix = " + fix);
		System.out.println("wartend = " + wartend);
		System.out.println("istVoll = " + istVoll);
	}
}

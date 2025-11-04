package h1;

public class H1_main {
	public static void main(String[]args){
		double guthaben = -100, monEingang = 200;
		int rating = -2;
		boolean warnhinweis = false, negativ = false;
		if (guthaben < 0) {
			negativ = true;
			if (monEingang >= guthaben) {
				rating++;
			}
			else {										//monEingang < guthaben muss nicht, da schon >= geprüft
				rating--;
				if (rating < 0) {
					warnhinweis = true;
				}
				else {
					warnhinweis = false;
				}
			}
		}
		else {
			negativ = false;
			if (guthaben > 0) {
				rating += 3;
			}
			else {										//== 0 muss nicht, da schon größer und kleiner geprüft
				rating += 2;
			}
		}
		System.out.println("Gutaben: " + guthaben);
		System.out.println("monatliches Einkommen: " + monEingang);
		System.out.println("Rating: " + rating);
		System.out.println("Guthaben ist negativ: " + negativ);
		System.out.println("Warnhinweis: " + warnhinweis);
	}
}

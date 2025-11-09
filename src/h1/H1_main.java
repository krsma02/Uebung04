package h1;

public class H1_main {

	public static void main(String[] args) {
		int zone = 8;
		double price = 2;
		switch (zone) {
		case 1:
			price = 2;
			break;
		case 2:
			price = 2.35;
			break;
		case 3:
		case 4:
			price = 2.85;
			break;
		case 5:
			price = 3.55;
			break;
		default: // Da die Zonenanzahl unbekannt ist, behandeln wir alle Zonen ab Zone 6 als
					// Standardfall
			price = 4;
			break;
		}
		System.out.println(price);
	}

}

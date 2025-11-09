package h2;

public class H2_main {

	public static void main(String[] args) {
		boolean x = true;
		boolean y = false;
		boolean a = true;
		boolean b = false;
		boolean c = true;
		int input = 10;
		boolean e1 = x == true;
		boolean e2 = y == true;
		boolean e3 = x != y;
		switch (input) {
		case 0:
			x = false;
			y = false;
			break;
		case 1:
			x = false;
			y = true;
			break;
		case 10:
			x = true;
			y = false;
			break;
		case 11:
			x = true;
			y = true;
			break;
		}
		a = e1 && e2;
		b = e1 || e3;
		c = !y;
		System.out.println("x hat den Wert: " + x);
		System.out.println("y hat den Wert: " + y);
		System.out.println("a hat den Wert: " + a);
		System.out.println("b hat den Wert: " + b);
		System.out.println("c hat den Wert: " + c);
	}
}

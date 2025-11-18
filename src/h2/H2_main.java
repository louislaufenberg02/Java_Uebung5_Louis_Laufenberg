package h2;

public class H2_main {
	public static void main(String[] args) {
		int n = 123456789, digits = 2;
		int[] a = new int[9];
		
		for (int i = 1 ; true ; i++) {
			double j = Math.pow(10, i);
			if (n < j) {
				digits = i;
				break;
			}
		}
		
		for (int i = 0 ; i < 9 ; i++) {
			a[a.length - 1 - i] = n % 10;
			n = n / 10;
		}
		
		for (int i = 0 ; i < a.length ; i++) {
			System.out.println(a[i]);
		}
		// digits = Integer.toString(n).length();
		 System.out.println("n hat: " + digits + " digits");
	}
}

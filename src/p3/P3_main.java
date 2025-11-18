package p3;

public class P3_main {
	public static void main(String[] args) {
		int[][] a = { {1,2,3}, {4,5,6}, {7,8,9} };
		int SummeDerMatrix = 0;
		
		for (int i = 0 ; i < a.length ; i++) {
			for (int j = 0 ; j < a.length ; j++ ) {
				a[i][j] += 1;
				System.out.println(a[i][j]);
				SummeDerMatrix += a[i][j] - 1;
				
				if (i == a.length - 1 && j == a.length - 1) {
					System.out.println("Summe der Elemente: " + SummeDerMatrix);
				}
			}
		}
		for (int i = 0 ; i < a.length ; i++) {
			for (int j = 2 ; j >= 0 ; j--) {
				a[j][i] -= 1;
				System.out.println(a[j][i]);
			}
		}
	}
}


		


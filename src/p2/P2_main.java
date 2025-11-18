package p2;

public class P2_main {
	public static void main(String[] args) {
		int numbers[] = {4,2,3,4,1};
		int max = 100, minIndex = 2;
		
		max = numbers[0];
		minIndex = numbers[0];
		
		for (int n = 0 ; n < numbers.length ; n++) {
			if (numbers[n] > max) {
				max = numbers[n];
			}
		}
		System.out.println(max);
		
		
		for (int n = 0 ; n < numbers.length ; n++) {
			if (minIndex == max) {
				minIndex = n;
				break;
			} else {
				minIndex = numbers[n + 1];
			}
		}
		System.out.println(minIndex);
		}
	}


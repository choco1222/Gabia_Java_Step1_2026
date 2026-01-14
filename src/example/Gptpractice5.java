package example;

public class Gptpractice5 {

	public static void main(String[] args) {

		int[] arr = { 4, 7, 10, 3, 6, 9, 12 };

		int evenCount = 0;
		int oddSum = 0;
		int i = 0;

		while (i < arr.length) {
			if (arr[i] >= 10) {
		        break;
		    }

			if (arr[i] % 2 == 0) {
				evenCount++;
			} else {
				oddSum += arr[i];
			}
			i++;
		}
		switch (evenCount) {

		case 0:
			System.out.println("EVEN 없음");
			break;
		case 1:
			System.out.println("EVEN 하나");
			break;
		default:
			System.out.println("EVEN 여러개");
			break;

		}

		System.out.println("oddSum = " + oddSum);

	}
}
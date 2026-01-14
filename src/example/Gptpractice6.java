package example;

public class Gptpractice6 {

	public static void main(String[] args) {

		int[] arr = { 2, 5, 8, 11, 4, 7, 6 };
		int evenSum = 0;
		int oddCount = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0 && arr[i] < 10) {
				evenSum += arr[i];

			} else if (arr[i] % 2 != 0 && arr[i] < 10) {
				oddCount++;

			} else {
				break;
			}
		} // for
		switch (oddCount) {
		case 0:
			System.out.println("ODD 없음");
			break;
		case 1:
			System.out.println("ODD 하나");
			break;
		case 2:
			System.out.println("ODD 여러개");
			break;
		}
		System.out.println("evenSum = " + evenSum);

	}

}

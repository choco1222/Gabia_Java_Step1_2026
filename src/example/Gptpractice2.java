package example;

public class Gptpractice2 {

	public static void main(String[] args) {

		int evenSum = 0;
		int oddSum = 0;

		int[] num = { 3, 7, 2, 9, 4, 6 };

		for (int i = 0; i < num.length; i++) {
			if (num[i] % 2 == 0) {
				evenSum += num[i];
			} else if (num[i] > 5) {
				oddSum += num[i];
			}
		}
		System.out.println("evenSum : " + evenSum);
		System.out.println("oddSum : " + oddSum);

	}

}

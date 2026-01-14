package chapter05;

public class Example04 {

	public double calculateAverage(int[] arr) { // 총점을 구한 후 평균을 구하여 리턴

		int sum = 0;
		double avg;

		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];
		} // for
		System.out.println("합계: " + sum);
		avg = sum / arr.length;
		return avg;
	}

	public static void main(String[] args) {
		Example04 calculator = new Example04();

		int[] numbers = { 5, 10, 15, 20, 25 };
		double average = calculator.calculateAverage(numbers);
		System.out.println("배열의 평균: " + average);
	}

}

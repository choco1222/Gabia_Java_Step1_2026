package chapter04;

public class EnhancedForLoop10 {

	public static void main(String[] args) {

		int numbers[] = { 10, 20, 30, 40, 50 };

		// EnhancedFor
		for (int num : numbers) {
			System.out.print(num + " ");
		}
		System.out.println();
		
		int num[] = { 5, 10, 15, 20, 25 };
		int sum = 0;
		
		for(int cal : num) {
			System.out.println(cal + " ");
			sum += cal;
		}
		System.out.println("합계: " +sum);
		
	}

}

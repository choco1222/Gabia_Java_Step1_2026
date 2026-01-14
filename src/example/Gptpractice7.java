package example;

public class Gptpractice7 {

	public static void main(String[] args) {
		
		int[][] data = { { 4, 7, 10 }, { 3, 6, 9 }, { 8, 5, 2 } };
		int evenSum = 0;
		int oddCount = 0;
		
		for(int i = 0; i < data.length; i++) {
			for(int j = 0; j < data[i].length; j++) {
				if(data[i][j] >= 9 ) {
					break;
				}
				else if(data[i][j] % 2 == 0) {
					evenSum += data[i][j];
				}else {
					oddCount++;
				}
			}
		}
		switch (oddCount) {
		case 0:
			System.out.println("ODD 없음");
			break;
		case 1:
			System.out.println("ODD 하나");
			break;
		default:
			System.out.println("ODD 여러개");
			break;
		}
		System.out.println("evenSum = " +evenSum);

	}

}

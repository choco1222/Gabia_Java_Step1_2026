package chapter04;

public class Example01_2 {

	public static void main(String[] args) {
		// for문을 이용 -> 각 행을 가져와서 / 각행의 열을 읽어서 sum에 누적하고(count++) 평균까지 구하여 출력
		int[][] array = { { 95, 86 }, { 83, 92, 96 }, { 78, 83, 93, 87, 88 } };

		double avg = 0;
		int count = 0;
		int sum[] = new int[3];

		for (int i = 0; i < array.length; i++) {
			sum[i] = 0;
			count = 0; // 행 바뀌면 초기화

			for (int j = 0; j < array[i].length; j++) {
				sum[i] += array[i][j];
				count++; 
			}

			avg = sum[i] / (double) count;

			// “줄단위로” 총점과 평균 같이 출력
			System.out.println("sum[" + i + "]: " + sum[i] + ", avg: " + Math.round(avg));
		}
	}
}

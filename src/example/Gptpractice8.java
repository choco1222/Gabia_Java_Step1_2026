package example;

public class Gptpractice8 {

	static int calc(int n) {
		if (n % 2 == 0) {
			n *= 2;
		} else {
			n += 3;
		}
		return n;
	}

	static void analyze(int value, int[] result) {
		if (value >= 10) {
			result[0]++;
		} else {
			result[1]++;
		}
	}

	public static void main(String[] args) {

		int[][] map = { { 5, 8, 3 }, { 12, 4, 6 }, { 7, 9, 2 } };
		int[] result = new int[2];
		for (int i = 0; i < map.length; i++) {
			for (int j = 0; j < map[i].length; j++) {
				int v = calc(map[i][j]);
				analyze(v, result);
				if (v >= 20) {
					break; // 현재 행(row) 중단
				}
			}
		}
		switch (result[0]) {
		case 0:
			System.out.println("HIGH 없음");
			break;
		case 1:
			System.out.println("HIGH 하나");
			break;
		default:
			System.out.println("HIGH 여러개");
		}
		System.out.println("LOW: " + result[1]);

	}

}

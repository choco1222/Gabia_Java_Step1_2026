package chapter04;

public class ArrayTest06 {

	public static void main(String[] args) {

		/*
		 * for이용 score점수 출력 => score[0]: 98 sum변수방에 점수 누적 avg변수방 선언후 평균 출력(단 실수타입)
		 */

		int score[] = { 98, 90, 87 };
		int sum = 0;
		double avg = 0;

		for (int i = 0; i < score.length; i++) {
			System.out.println("score[" + i + "]: " + score[i]);
			sum += score[i];
			avg = sum / (double)(score.length);
			System.out.println("누적점수의 합계:" +sum);
		}
		System.out.println();
		System.out.println("총 점수의 합계:" +sum);
		System.out.println("총 점수의 평균:" + Math.round(avg));

	}

}

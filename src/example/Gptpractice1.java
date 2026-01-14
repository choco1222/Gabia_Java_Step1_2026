package example;

public class Gptpractice1 {

	public static void main(String[] args) {

		int[] score = { 78, 92, 85, 66, 95, 88 };
		char grade;

		for (int i = 0; i < score.length; i++) {
			if (score[i] >= 90) {
				grade = 'A';

			} else if (score[i] >= 80) {
				grade = 'B';

			} else if (score[i] >= 70) {
				grade = 'C';

			} else {
				grade = 'D';

			}
			System.out.println(score[i] + " : " + grade);
		}

	}

}

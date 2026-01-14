package example;

public class Gptpractice4 {

	public static void main(String[] args) {

		char[] grade = { 'A', 'B', 'C', 'A', 'D', 'B', 'A' };

		int total = 0;
		int score = 0;

		for (int i = 0; i < grade.length; i++) {

			switch (grade[i]) {
			case 'A':
				score = 10;
				break;
			case 'B':
				score = 7;
				break;
			case 'C':
				score = 5;
				break;
			case 'D':
				score = 0;
				break;

			}
			total += score;
		}
		System.out.println("total = " + total);

	}

}

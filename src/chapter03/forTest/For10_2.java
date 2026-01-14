package chapter03.forTest;

public class For10_2 {

	public static void main(String[] args) {

		for (int job = 1; job <= 3; job++) { //직업별 이름, 골드

			String name = "";
			int gold = 0;

			switch (job) {
			case 1: 
				name = "전사";
				gold = 1000;
				break;
			
			case 2: 
				name = "마법사";
				gold = 1500;
				break;
			
			case 3: 
				name = "궁수";
				gold = 1200;
				break;

			}
			System.out.println("=== " + name + " ==="); //출력
			
			int sum = 0;
			for (int level = 1; level < 5; level++) { //계산
				int gain = level * gold;

				sum += gain;
				System.out.println("레벨 " + level + " -> " + (level + 1) + ": " + gain + "골드, 누적: " + sum + "골드");
			}
			System.out.println(name + "총 획득 골드: " + sum + "골드");
			System.out.println();

		}
		System.out.println("게임 끝! 모험을 즐기세요!");

	}
}
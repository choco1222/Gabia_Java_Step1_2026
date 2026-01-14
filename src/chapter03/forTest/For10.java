package chapter03.forTest;

public class For10 {

	public static void main(String[] args) {

		System.out.println("=== 전사 ===");
		int sum = 0;
		for (int i = 1; i < 5; i++) {
			int gold = i * 1000;
			sum += gold;
			System.out.println("레벨 " + i + " -> " + (i + 1) + ": " + gold + "골드, 누적: " + sum + "골드");
		}
			System.out.println("전사 총 획득 골드: " + sum + "골드");
			System.out.println();
		//전사
		System.out.println("=== 마법사 ===");
		int sum1 = 0;
		for (int i = 1; i < 5; i++) {
			int gold = i * 1500;
			sum1 += gold;
			System.out.println("레벨 " + i + " -> " + (i + 1) + ": " + gold + "골드, 누적: " + sum1 + "골드");
		}
		System.out.println("마법사 총 획득 골드: " + sum1 + "골드");
		System.out.println();
		//마법사
		System.out.println("=== 궁수 ===");
		int sum2 = 0;
		for (int i = 1; i < 5; i++) {
			int gold = i * 1200;
			sum2 += gold;
			System.out.println("궁수 " + i + " -> " + (i + 1) + ": " + gold + "골드, 누적: " + sum2 + "골드");
		}
		System.out.println("궁수 총 획득 골드: " + sum2 + "골드");
		System.out.println();
		//궁수
		System.out.println("게임 끝! 모험을 즐기세요!");
		//마무리

	}

}

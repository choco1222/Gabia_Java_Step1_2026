package chapter03.forTest;

public class For09 {

	public static void main(String[] args) {

		System.out.println("=== 연필 ===");
		for (int i = 1; i <= 5; i++) {
			System.out.println("연필 " + i + "개: " + i * 500 + "원");
		}
		System.out.println();

		System.out.println("=== 공책 ===");
		for (int i = 1; i <= 5; i++) {
			System.out.println("공책 " + i + "개: " + i * 1000 + "원");
		}
		System.out.println();

		System.out.println("=== 지우개 ===");
		for (int i = 1; i <= 5; i++) {
			System.out.println("지우개 " + i + "개: " + i * 300 + "원");
		}
		System.out.println();

	}

}

package chapter03.whileTest;

import java.util.Scanner;

public class Example07 {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		boolean run = true;
		int choice, count, temperature, size;
		String menu;
		int totalPrice = 0;

		while (run) {
			System.out.println("1. 커피 주문 | 2. 디저트 주문 | 3. 영수증 출력 | 4. 종료");
			System.out.println("-----------------------------------------------");
			System.out.print("선택>> ");

			choice = Integer.parseInt(scan.nextLine());

			if (choice == 1) { // 커피 주문
				System.out.print("주문 수량: ");
				count = Integer.parseInt(scan.nextLine());
				System.out.print("온도 선택 (1. HOT / 2. ICE): ");
				temperature = Integer.parseInt(scan.nextLine());
				String temperaturename = "";
				String sizename = "";
				int UnitPrice = 4000;

				if (temperature == 1) {
					temperaturename = "HOT";
				} else if (temperature == 2) {
					temperaturename = "ICE";
					UnitPrice += 500;
				}
				System.out.print("사이즈 (1.Regular / 2.Large): ");
				size = Integer.parseInt(scan.nextLine());
				if (size == 1) {
					sizename = "Regular";
				} else if (size == 2) {
					sizename = "Large";
					UnitPrice += 500;
				}
				System.out.println("\n=== 커피 주문 내역 ===");
				for (int i = 1; i <= count; i++) {
					System.out.println(i + "." + temperaturename + " 아메리카노 (" + sizename + ") - " + UnitPrice + "원");
				} // for
				totalPrice = UnitPrice * count;
				System.out.println("총 금액: " + totalPrice + "원\n");

				// 영수증 누적 (배열 없이 문자열로)

			}

			else if (choice == 2) { // 디저트 주문
				int UnitPrice = 3000;
				System.out.print("주문 수량: ");
				count = Integer.parseInt(scan.nextLine());
				System.out.print("디저트 종류 선택: ");
				menu = scan.nextLine();
				System.out.println("\n=== 디저트 주문 내역 ===");
				for (int i = 1; i <= count; i++) {
					System.out.println(i + ". " + menu + " - " + UnitPrice + "원");
				}
				totalPrice += UnitPrice * count;
				System.out.println("총 금액: " + totalPrice + "원\n");
				
			} else if (choice == 3) { // 영수증 출력
				System.out.println("\n╔═══════════════════════════════════════╗");
				System.out.println("║            📜 영 수 증 📜             ║");
				System.out.println("╠═══════════════════════════════════════╣");
				System.out.println("║  스마트 카페에서 구매해주셔서        ║");
				System.out.println("║  감사합니다!                        ║");
				System.out.println("╚═══════════════════════════════════════╝\n");
			} else if (choice == 4) {
				System.out.println("종료");
				run = false;
			} // if
		} // w

	}// m

}// c

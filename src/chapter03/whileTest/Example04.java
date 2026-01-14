package chapter03.whileTest;

import java.util.Scanner;

public class Example04 {

	public static void main(String[] args) {

		boolean run = true; // switch
		int balance = 0; // 예금(+), 출금(-)

		Scanner scan = new Scanner(System.in);

		while (run) {
			System.out.println("--------------------------------");
			System.out.println("1.예금 | 2.출금 | 3.잔고 | 4. 종료");
			System.out.println("--------------------------------");
			System.out.print("선택> ");
			int num = Integer.parseInt(scan.nextLine());

			// nextLine으로 받으면 엔터로 발생되는 줄을 무시
			// nextInt로 받으면 정수만 변수에 입력되고 엔터를 입력하는 순간 한줄이 버퍼에 걸림
			// 이후 scan.nextLine을 사용하면 버퍼의 한줄을 가져와서 에러 발생

			if (num == 1) {
				System.out.print("예금액> ");
				int deposit = Integer.parseInt(scan.nextLine());
				balance += deposit;
			} else if (num == 2) {
				System.out.print("출금액> ");
				int withdraw = Integer.parseInt(scan.nextLine());
				balance -= withdraw;

			} else if (num == 3) {
				System.out.println("잔고> " + balance);

			} else if (num == 4) {
				System.out.print("종료");
				run = false;
			} else {
				System.out.println("잘못 입력하셨습니다.");
				run = false;
			}

		} // while
		System.out.println();
	} // main

}
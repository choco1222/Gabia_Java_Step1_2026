package chapter06;

import java.util.Scanner;

public class UpDownMain {

	public static void main(String[] args) {

		int select;
		boolean check = true;
		int answer;
		
		//객체생성
		UpDown updown = new UpDown();
		
		Scanner scan = new Scanner(System.in);
		
		//무작위 숫자 생성
		
			answer = updown.randomnumber();
			
		//게임 실행
		while(check) {
			System.out.print("숫자를 입력하세요(1~50): ");
			
			select = Integer.parseInt(scan.nextLine());
			check = updown.compare(select, answer);
			
			
		}
				
	}

}

package chapter03.switchTest;

public class SwitchCase05 {

	public static void main(String[] args) {
		
		int num = (int)(Math.random()*10)+1;
		//System.out.println(num);

		switch (num) {
		case 1, 2, 3:
			System.err.println("점수를 획득하지 못했습니다.");
		break;
		default:
			System.out.println(num+ "점을 획득하였습니다.");
		
		}

	}
}
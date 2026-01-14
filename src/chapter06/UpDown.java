package chapter06;

public class UpDown {

	int answer;
	int count = 0;

	// 무작위 숫자 생성
	public int randomnumber() {

		answer = (int) (Math.random() * 50) + 1; // 1~50
		return answer;

	}

	// 숫자비교
	public boolean compare(int num, int answer) {
		if (num < answer) {
			System.out.println("UP");
			count++;
			return true;
		} else if (num > answer) {
			System.out.println("DOWN");
			count++;
			return true;
		} else {
			System.out.println(count + "회 만에 정답!!");	
			return false;
		}
	}

}
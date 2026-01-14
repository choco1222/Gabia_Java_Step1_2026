package chapter06;

public class StdInfo {

	// 멤버변수 = 필드
	public String studentName;
	public int grade;
	public int money;

	public StdInfo() {
		// TODO Auto-generated constructor stub
	}

	public StdInfo(String studentName, int money) {
		this.studentName = studentName;
		this.money = money;
	}

	// 버스
	public void takeBus(Bus bus) {
		bus.take(1400); // 버스회사 수입
		this.money -= 1400; // 학생지출
	}

	public void takeSubway(Subway subway) {
		subway.take(1800); // 버스회사 수입
		this.money -= 1800; // 학생지출
	}

	// 잔액
	public void showInfo() {
		System.out.println(studentName + "님의 잔액은 " + money + "원 입니다");
	}

}

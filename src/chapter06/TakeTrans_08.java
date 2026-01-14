package chapter06;

public class TakeTrans_08 {

	public static void main(String[] args) {

		// 학생 2명 생성(studentJames, studentTom)
		StdInfo studentJames = new StdInfo("James", 20000);
		StdInfo studentTom = new StdInfo("Tom", 23000);
		
		//studentJames가 bus100번 버스타기
		Bus bus = new Bus(100);
		studentJames.takeBus(bus);
		//학생잔액 확인
		studentJames.showInfo();
		//버스 수입
		bus.showinfo();
		
		System.out.println("---------------------------------");
		
		//studentTom이 bus999번 버스 타기
		Bus bus1 = new Bus(999);
		studentTom.takeBus(bus1);
		//학생 잔액 확인
		studentTom.showInfo();		
		//버스 수입
		bus1.showinfo();
		
		System.out.println("---------------------------------");
		
		Subway subwayGreen = new Subway("2");
		studentJames.takeSubway(subwayGreen);
		studentJames.showInfo();
		subwayGreen.showinfo();
		
		System.out.println("---------------------------------");
		
		Subway subwayOrange = new Subway("3");
		studentTom.takeSubway(subwayOrange);
		studentTom.showInfo();
		subwayOrange.showinfo();
		
	}

}

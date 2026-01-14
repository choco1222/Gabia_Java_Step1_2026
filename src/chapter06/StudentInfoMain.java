package chapter06;

public class StudentInfoMain {

	public static void main(String[] args) {

		//오버로드 생성자
		StudentInfo_06 studentchoi = new StudentInfo_06(1000, "최백설", 3, "서울");
		
		//출력
		System.out.println(studentchoi.studentID);
		System.out.println(studentchoi.getStudentName());
		System.out.println(studentchoi.grade);
		System.out.println(studentchoi.address);
	
		//기본생성자
		StudentInfo_06 studentKim = new StudentInfo_06();
		
		studentKim.setStudentName("김군");
		studentKim.address = "경기";
		System.out.println();
		System.out.println(studentKim.getStudentName());
		System.out.println(studentKim.address);
		
	}

}

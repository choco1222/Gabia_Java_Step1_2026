package chapter06;

public class TeamGroup {

	//멤버변수
	private TeamMember_05[] member = new TeamMember_05[6];
	//int[] arr = new int[6];
	
	//초기화 메서드
	public void init() {
		
		member[0] = new TeamMember_05("가", "남");
		member[1] = new TeamMember_05("나", "여");
		member[2] = new TeamMember_05("다", "남");
		member[3] = new TeamMember_05("라", "여");
		member[4] = new TeamMember_05("마", "남");
		member[5] = new TeamMember_05("바", "여");
		
	}//init
	
	//출력
	public void Disp() {
		
		for(int i = 0; i < member.length; i++) {
			System.out.print("성명: " + (member[i].getName()));
			System.out.println(" 성별: " + (member[i].getGender()));
		}
		
	}
	
}

package chapter05;

public class MethodTest_12 {
	
	public static int add(int a, int b) { //정수의 합
		int result = a + b;
		return result;
	}
	public static double add(double a, double b) { //실수의 합
		return a + b; 
	}

	public static void main(String[] args) {

		int sum = add(5, 7);
		double sumDouble = add(3.5, 7.2);

		System.out.println("합계(int): " + sum);
		System.out.println("합계(double): " + sumDouble);
		
	}

}

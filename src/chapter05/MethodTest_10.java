package chapter05;

public class MethodTest_10 {

	public static void printHello() {
		System.out.println("Hello");
	}
	
	public void printHello1() {
		System.out.println("Hello");
	}
	
	public static void main(String[] args) {

		printHello();
		
		MethodTest_10 obj = new MethodTest_10();
		
		obj.printHello1();
		
	}

}

package chapter04;

public class ArgsTest02 {

	public static void main(String[] args) {
		// 배열의 선언
		int a[] = new int[5];

		int[] b; // fixed length

		args = new String[2];
		args[0] = "10";
		args[1] = "20";

		String sum = args[0] + args[1];

		System.out.println(sum);

		int aVal, bVal;

		if (args.length == 2) {
			aVal = Integer.parseInt(args[0]);
			bVal = Integer.parseInt(args[1]);
		} else {
			aVal = 0;
			bVal = 0;
		}

		System.out.println("------------------");
		int Total = aVal + bVal;
		System.out.println("산술연산: " + Total);

	}

}

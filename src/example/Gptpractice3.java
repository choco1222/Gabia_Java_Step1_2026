package example;

public class Gptpractice3 {

	public static void main(String[] args) {

		int[] data = { 5, 12, 7, 20, 9, 3 };

		int i = 0;
		int sum = 0;
		int count = 0;

		while (i < data.length) {
			if(data[i] >= 10) {
				sum += data[i];		
				i++;
			}else {
				count++;
				i++;
			}
		}
		System.out.println("sum = " +sum);
		System.out.println("count = " +count);
	}

}

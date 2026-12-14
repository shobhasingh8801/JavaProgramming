package Practice.NumberSystem;

public class SumOfEvenDigit {
	public static void main(String[] args) {
		int n = 123456;
		System.out.println(sum(n));
	}

	private static int sum(int n) {
		int addition = 0;
		while(n > 0) {
			int digit = n % 10;
			if(digit % 2 == 0) {
				addition = addition + digit;
			}
			n = n / 10;
		}
		return addition;
	}
}

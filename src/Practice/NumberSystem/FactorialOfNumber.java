package Practice.NumberSystem;

public class FactorialOfNumber {
	public static void main(String[] args) {
		int  n = 3;
		System.out.println(factorial(n));
	}

	private static int factorial(int n) {
		int fact = 1;
		for(int i = 1; i <= n; i++) {
			fact = fact * i;
		}
		return fact;
	}
}

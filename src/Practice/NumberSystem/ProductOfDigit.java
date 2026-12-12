package Practice.NumberSystem;

public class ProductOfDigit {
	public static void main(String[] args) {
		int n = 123;
		System.out.println(product(n));
	}

	private static int product(int n) {
		int prod = 1;
		while(n > 0) {
			int rem = n % 10;
			prod = prod * rem;
			n = n / 10;
		}
		return prod;
	}
}

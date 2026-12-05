package Practice.NumberSystem;

public class CountDigit {
	public static void main(String[] args) {
		int n = 12345;
		System.out.println(countNum(n));
	}

	private static int countNum(int n) {
		int count = 0;
		while(n > 0) {
			n = n / 10;
			count++;
		}
		return count;
	}
}

package Practice.NumberSystem;

public class NeonNumber {
	public static void main(String[] args) {
		int n = 9;
		if(isNeon(n)) {
			System.out.println(n + " is Neon");
		} else {
			System.out.println(n+ " in not Neon");
		}
	}

	private static boolean isNeon(int n) {
		int sqr = n * n;
		int sum = 0;
		while(sqr > 0) {
			int dig = sqr % 10;
			sum = sum + dig;
			sqr = sqr / 10;
		}
		if(sum == n) return true;
		else return false;
	}

}

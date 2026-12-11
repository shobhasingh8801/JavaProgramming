package Practice.NumberSystem;

public class PerfectNumber {
    public static void main(String[] args) {
    		int n = 28;
    		if(isPerfect(n)) {
    			System.out.println(n + " is Perfect");
    		} else {
    			System.out.println(n + " is not Perfect");
    		}
	}
	private static boolean isPerfect(int n) {
		int sum = 0;
		for(int i = 1; i <= n/2; i++) {
			if(n % i == 0) {
				sum = sum + i;
			}
		}
		if(sum == n) {
			return true;
		} else {
			return false;
		}
	}
}

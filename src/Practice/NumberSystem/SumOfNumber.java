package Practice.NumberSystem;

//public class SumOfNumber {
//	public static void main(String[] args) {
//		int n = 123;
//		System.out.println(addition(n));
//	}
//
//	private static int addition(int n) {
//		int sum = 0;
//		while(n > 0) {
//			int rem = n % 10;
//			sum = sum + rem;
//			n = n / 10;
//		}
//		return sum;
//	}
//}

public class SumOfNumber {
	public static void main(String[] args) {
		int n = 123;
		int sum = 0;
		while(n > 0) {
			int temp = n % 10;
			sum = sum + temp;
			n = n / 10;
		}
		System.out.println(sum);
	}
}
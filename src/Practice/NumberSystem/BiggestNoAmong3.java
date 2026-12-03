package Practice.NumberSystem;

public class BiggestNoAmong3 {
	public static void main(String[] args) {
		int a = 10, b = 8, c = 5;
		int big = a;
		if(b > big) {
			big = b;
		}
		if(c > big) {
			big = c;
		}
		System.out.println(big);
	}
}

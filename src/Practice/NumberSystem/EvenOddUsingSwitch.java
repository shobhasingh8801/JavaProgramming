package Practice.NumberSystem;

public class EvenOddUsingSwitch {
	public static void main(String[] args) {
		int n = 7;
		switch(n % 2) {
		case 0 :
			System.out.println("Even");
			break;
		case 1 :
			System.out.println("Odd");
		}
	}
}

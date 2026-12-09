package Practice.NumberSystem;

public class LeapYear {
	public static void main(String[] args) {
		int y = 400;
		if((y % 4 == 0 && y % 100 != 0) || y % 400 == 0) {
			System.out.println("Leap Year");
		} else {
			System.out.println("Not a Leap Year");
		}
	}
}

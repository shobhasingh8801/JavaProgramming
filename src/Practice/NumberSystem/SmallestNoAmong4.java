package Practice.NumberSystem;

public class SmallestNoAmong4 {
	public static void main(String[] args) {
		int a = 10, b = 20, c = 5, d = 2;
		int small = a;
		if(b < small)
			small = b;
		if(c < small)
			small = c;
		if(d < small)
			small = d;
		System.out.println(small);
	}
}

package test2;

public class Pattern {
	public static void main(String[] args) {
		int n = 5;
		int sp = 0;
		for(int i = 1; i <= n; i++) {
			for(int j = 1; j <= sp; j++) {
				System.out.print("  ");
			}
			for(int j = 1; j <= 2*(n - i) + 1; j++) {
				if(i % 2 == 1) {
				System.out.print((char)(j + 64) + " ");
				} else {
					System.out.print((char)(j + 96) + " ");
				}
			}
			System.out.println(); sp++;
		}
	}
}

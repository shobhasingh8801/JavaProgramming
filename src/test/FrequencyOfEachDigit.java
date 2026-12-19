package test;

public class FrequencyOfEachDigit {
	public static void main(String[] args) {
		int n = 34253;
		int[] freq = new int[10];
		while(n > 0) {
			int digit = n % 10;
			freq[digit]++;
			n = n / 10;
		}
		for(int i = 0; i < 10; i++) {
			if(freq[i] > 0) {
				System.out.println(i + "->" + freq[i] + " times");
			}
		}
	}
}

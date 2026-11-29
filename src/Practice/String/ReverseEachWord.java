package Practice.String;

public class ReverseEachWord {
	public static void main(String[] args) {
		String s = "ram is good";
		String result =" ";
		String a[] = s.split(" ");
		for(int i = 0; i<=a.length-1; i++) {
			String revword = revers(a[i]);
			result = result + revword+ " ";
		}
		System.out.println(result);
	}

	private static String revers(String s) {
		char ch[] = s.toCharArray();
		int i = 0, j = ch.length - 1;
		while(i < j) {
			char temp = ch[i];
			ch[i] = ch[j];
			ch[j] = temp;
			i++; j--;
		}
		return new String(ch);
	}
}

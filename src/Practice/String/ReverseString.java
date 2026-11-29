package Practice.String;

public class ReverseString {
//	public static void main(String[] args) {
//		String s = "shobha";
//		System.out.println(reverse(s));
//	}
//
//	private static String reverse(String s) {
//		return new StringBuilder(s).reverse().toString();
//	}

	public static void main(String[] args) {
		String s = "Rahul";
		System.out.println(reverse(s));
	}

	private static String reverse(String s) {
		char ch[] = s.toCharArray();
		int i = 0; int j = ch.length - 1;
		while(i < j) {
			char temp = ch[i];
			ch[i] = ch[j];
			ch[j] = temp;
			i++; j--;
		}
		return new String(ch);
	}
}

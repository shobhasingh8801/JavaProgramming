package Practice.String;

public class VowelInString {
	public static void main(String[] args) {
		String s = "shobha";
		for(int i = 0; i <= s.length() - 1; i++) {
			char ch = s.charAt(i);
			if(("aeiouAEIOU").indexOf(ch) != -1) {
				System.out.println(ch);
			}
		}
	}
}

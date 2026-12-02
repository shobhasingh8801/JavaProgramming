package Practice.String;

public class UpperToLowerAndLlowerToUpper {
	public static void main(String[] args) {
		String s = "abcABC";
		char ch[] = s.toCharArray();
		for(int i = 0; i <= ch.length - 1; i++) {
			if(Character.isUpperCase(ch[i])) {
				ch[i] = Character.toLowerCase(ch[i]);
			} else if(Character.isLowerCase(ch[i])) {
				ch[i] = Character.toUpperCase(ch[i]);
			}
		}
		System.out.println(ch);
	}
}

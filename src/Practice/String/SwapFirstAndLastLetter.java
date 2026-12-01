package Practice.String;

public class SwapFirstAndLastLetter {
	public static void main(String[] args) {
		String s = "I am Shobha";
		String words[] = s.split(" ");
		for(int i = 0; i <= words.length -1 ; i++) {
			char ch[] = words[i].toCharArray();
			char temp = ch[0];
			ch[0] = ch[ch.length-1];
			ch[ch.length-1] = temp;
			System.out.print(new String(ch)+ " ");
		}
	}
}

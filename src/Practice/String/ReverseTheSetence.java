package Practice.String;

public class ReverseTheSetence {
	public static void main(String[] args) {
		String s = "ram is good";
		String ans = "";
		String words[] = s.split(" ");
		for(int i = words.length-1; i >= 0; i--) {
			ans = ans + words[i] + " ";
		}
		System.out.println(ans);
	}
}

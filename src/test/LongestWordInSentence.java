package test;

public class LongestWordInSentence {
	public static void main(String[] args) {
		String str = "Scanner is a class";
		String longest = "";
		String word = "";
		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if(ch != ' ') {
				word = word + ch;
			} else {
				if(word.length() > longest.length()) {
					longest = word;
				}
				word = " ";
			}
		}
		if(word.length() > longest.length()) {
			longest = word;
		}
		System.out.println("Longest word is : " +longest);
	}
}

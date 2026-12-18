package test;

public class AllVowelsInWords {
	public static void main(String[] args) {
		String str = "Apple Education Hello Orange";
		String words[] = str.split(" ");
		for(int i = 0; i < words.length; i++) {
			String word = words[i].toLowerCase();
			if(word.contains("a") &&
					word.contains("e") &&
					word.contains("i") &&
					word.contains("o") &&
					word.contains("u")) {
				System.out.println(word);
			}
		}
	}
}

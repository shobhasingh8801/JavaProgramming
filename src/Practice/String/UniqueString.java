package Practice.String;

import java.util.HashSet;

public class UniqueString {
	public static void main(String[] args) {
		String s = "Rahul";
		if(isUnique(s)) {
			System.out.println(s + " is Unique");
		} else {
			System.out.println(s + " is not Unique");
		}
	}

	private static boolean isUnique(String s) {
		HashSet<Character> set = new HashSet<>();
		for(int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if(set.contains(ch)) {
				return false;
			} else {
				set.add(ch);
			}
		}
		return true;
	}
}

package test2;

public class CheckPallindrome {
	public static void main(String[] args) {
		String s = "A man, a plan, a canal: Panama";
		s = s.toLowerCase();
		s = s.replaceAll("[^a-z0-9]","");
		int left = 0;
		int right = s.length() - 1;
		boolean isPallindrome = true;
		while(left < right) {
			if(s.charAt(left) != s.charAt(right)) {
				isPallindrome = false;
				break;
			}
			left++;
			right--;
		}
		System.out.println(isPallindrome);
	}
}

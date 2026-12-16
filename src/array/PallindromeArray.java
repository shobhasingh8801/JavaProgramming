package array;

public class PallindromeArray {
	public static void main(String[] args) {
		int sum = 0;
		int arr[] = {2,11,22,34,121,1};
		for(int i = 0; i <= arr.length -1; i++) {
			if(isPallindrome(arr[i])) {
				sum = sum + arr[i];
			}
		}
		System.out.println(sum);
	}
	public static boolean isPallindrome(int n) {
		int rev = 0; int org = n;
		while(n > 0) {
			int digit = n % 10;
			rev = rev * 10 + digit;
			n = n /10;
		}
		return rev == org;
	}
}

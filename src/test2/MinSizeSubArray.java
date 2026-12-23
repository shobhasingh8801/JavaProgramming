package test2;

import java.util.Scanner;

public class MinSizeSubArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int target = sc.nextInt();
		int n = sc.nextInt();
		int[] nums = new int[n];
		for(int i = 0; i < n; i++) {
			nums[i] = sc.nextInt();
		}
		int left = 0;
		int sum = 0;
		int minLength = Integer.MAX_VALUE;
		for(int right = 0; right < n; right++) {
			sum = sum + nums[right];
			while(sum >= target) {
				minLength = Math.min(minLength, right - left + 1);
				sum = sum - nums[left];
				left++;
			}
		}
		System.out.println(minLength == Integer.MAX_VALUE ? 0 : minLength);
		sc.close();
	}
}

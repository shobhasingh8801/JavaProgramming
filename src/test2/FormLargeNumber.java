package test2;

import java.util.Arrays;
import java.util.Scanner;

public class FormLargeNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String num = sc.next();
		char[] arr = num.toCharArray();
		Arrays.sort(arr);
		for(int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i]);
		}
		sc.close();
	}
}

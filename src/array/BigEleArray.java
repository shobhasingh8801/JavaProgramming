package array;

public class BigEleArray {
	public static void main(String[] args) {
		int arr[] = {2,4,6,8,0,9};
		int big = arr[0];
		for(int i = 1; i <= arr.length - 1; i++) {
			if(arr[i] > big) {
				big = arr[i];
			}
		}
		System.out.println(big);
	}
}

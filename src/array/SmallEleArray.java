package array;

public class SmallEleArray {
	public static void main(String[] args) {
		int arr[] = {0,23,45,34,1};
		int small = arr[0];
		for(int i = 1; i <= arr.length - 1; i++) {
			if(arr[i] < small) {
				small = arr[i];
			}
		}
		System.out.println(small);
	}
}

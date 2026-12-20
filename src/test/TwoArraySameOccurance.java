package test;

public class TwoArraySameOccurance {
	public static void main(String[] args) {
		int arr1[] = {30,20,10,20};
		int arr2[] = {10,20,30,20};
		if(arr1.length != arr2.length) {
			System.out.println("Not Equal");
			return;
		}
		int freq[] = new int[100];
		for(int i = 0; i < arr1.length; i++) {
			freq[arr1[i]]++;
			freq[arr2[i]]--;
		}
		boolean result = true;
		for(int i = 0; i < freq.length; i++) {
			if(freq[i] != 0) {
				result = false;
				break;
			}
		}
		if(result) {
			System.out.println("Both Arrays are equal");
		} else {
			System.out.println("Both arrays are not equal");
		}
	}
}

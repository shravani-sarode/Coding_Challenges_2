//Find the difference between the maximum and minimum element in the array.

package challenge;

import java.util.Scanner;

public class CodingChallenge3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		int[] arr = new int[N];
		
		for(int i = 0; i < N; i++) {
			arr[i] = sc.nextInt();
	}
		int max = arr[0];
		int min = arr[0];
		
		for(int i = 1; i < N; i++) {
			if(arr[i] > max) {
				max = arr[i];
			}
			if(arr[i] < min) {
				min = arr[i];
			}
		}
		int difference = max - min;
		System.out.println(difference);
		sc.close();
	}
}

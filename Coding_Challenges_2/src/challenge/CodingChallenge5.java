// Find the maximum sum of consecutive elements in the array.

package challenge;

import java.util.Scanner;
public class CodingChallenge5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		int[] arr = new int[N];
		
		for(int i = 0; i < N; i++) {
			arr[i] = sc.nextInt();
		}
		
		 int maxSum = arr[0];
	     int currentSum = arr[0];

	    for (int i = 1; i < N; i++) {
	    currentSum = Math.max(arr[i], currentSum + arr[i]);
	      maxSum = Math.max(maxSum, currentSum);
	        }

	        // Print result
	        System.out.println(maxSum);

	        sc.close();


	}

}

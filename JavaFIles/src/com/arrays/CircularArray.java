package com.arrays;

public class CircularArray {

	public static int maxCircularSum(int[] arr) {

		int totalSum = 0;
		
		int currentMax = 0;
		int maxSum = Integer.MIN_VALUE;

		int currentMin = 0;
		int minSum = Integer.MAX_VALUE;

		for (int num : arr) {
			// Maximum subarray sum
			currentMax = Math.max(num, currentMax + num);
			maxSum = Math.max(maxSum, currentMax);

			// Minimum subarray sum
			currentMin = Math.min(num, currentMin + num);
			minSum = Math.min(minSum, currentMin);

			totalSum += num;
		}

		// All elements are negative
		if (maxSum < 0) {
			return maxSum;
		}

		int circularSum = totalSum - minSum;
		return Math.max(maxSum, circularSum);
	}

	public static void main(String[] args) {
		int[] arr = { 5, -3, 5 };
		System.out.println(maxCircularSum(arr));
	}
}
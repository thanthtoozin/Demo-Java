package com.mtiger.demo_java;

import java.util.HashMap;
import java.util.Map;

public final class TwoSum {
	private TwoSum() {
	}

	public static int[] twoSumIndices(int[] nums, int target) {
		if (nums == null)
			throw new IllegalArgumentException("ALLLLL  nums is null");
		if (nums.length < 2)
			throw new IllegalArgumentException("need at least two elements");

		Map<Integer, Integer> seen = new HashMap<>();
		for (int i = 0; i < nums.length; i++) {
			int x = nums[i];
			Integer j = seen.get(target - x);
			if (j != null)
				return new int[] { j, i };
			seen.putIfAbsent(x, i);
		}
		throw new IllegalArgumentException("no two sum solution found");
	}

	public static void main(String[] args) {
		int[] r = twoSumIndices(new int[] { 2, 7, 11, 15 }, 9);
		System.out.println("Indices: " + r[0] + ", " + r[1]);
	}
}
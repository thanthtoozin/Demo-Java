package com.mtiger.demo_java;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TwoSumTest {
	@Test
	void findsPair() {
		assertArrayEquals(new int[] { 0, 1 }, TwoSum.twoSumIndices(new int[] { 2, 7, 1 }, 9));
	}

	@Test
	void worksWithNegatives() {
		assertArrayEquals(new int[] { 0, 2 }, TwoSum.twoSumIndices(new int[] { -3, 4, 3, 1 }, 0));
	}

	@Test
	void duplicates() {
		assertArrayEquals(new int[] { 0, 1 }, TwoSum.twoSumIndices(new int[] { 3, 3 }, 6));
	}
}

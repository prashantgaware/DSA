package learning;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MedianOfTwoSortedArrays {
    public static int findMedianSortedArray(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int[] merged = new int[m + n];
        IntStream.range(0, m).forEach(i -> merged[i] = nums1[i]);
        IntStream.range(0, n).forEach(i -> merged[m + i] = nums2[i]);

        Arrays.sort(merged);
        if (merged.length % 2 == 0) {
            return (merged[merged.length / 2 - 1] + merged[merged.length / 2]) / 2;
        } else {
            return merged[merged.length / 2];
        }
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 3};
        int[] nums2 = {2};
        int median = findMedianSortedArray(nums1, nums2);
        System.out.println("The median of the two sorted arrays is: " + median);
    }
}

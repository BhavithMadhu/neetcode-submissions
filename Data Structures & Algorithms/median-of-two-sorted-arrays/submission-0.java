
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int m = nums1.length;
        int n = nums2.length;

        int[] arr = new int[m + n];

        int i = 0, j = 0, k = 0;

        // Merge both sorted arrays
        while(i < m && j < n) {
            if(nums1[i] <= nums2[j]) {
                arr[k++] = nums1[i++];
            }
            else {
                arr[k++] = nums2[j++];
            }
        }

        // Copy remaining elements from nums1
        while(i < m) {
            arr[k++] = nums1[i++];
        }

        // Copy remaining elements from nums2
        while(j < n) {
            arr[k++] = nums2[j++];
        }

        // Find median
        int total = m + n;

        if(total % 2 == 1) {
            return arr[total / 2];
        }
        else {
            return (arr[total / 2 - 1] + arr[total / 2]) / 2.0;
        }
    }
}

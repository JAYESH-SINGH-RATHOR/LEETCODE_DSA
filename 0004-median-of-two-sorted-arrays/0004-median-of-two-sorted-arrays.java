class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int res[] = new int[n + m];
        int i = 0, j = 0;
        int idx = 0;
        while(i < n && j < m){
            if(nums1[i] <= nums2[j]){
                res[idx++] = nums1[i++];
            }else{
                res[idx++] = nums2[j++];
            }
        }
        while(i < n){
            res[idx++] = nums1[i];
            i++;
        }
        while(j < m){
            res[idx++] = nums2[j];
            j++;
        }
        int totallength = res.length;
        if(totallength % 2 == 1){
            return res[totallength / 2];
        }else{
            return (res[totallength / 2] + res[totallength / 2 - 1]) / 2.0;
        }
    }
}
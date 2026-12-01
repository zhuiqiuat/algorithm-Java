public class P88 {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int l = m - 1;
        int r = n - 1;
        int now = m + n - 1;
        while(l >= 0 && r >= 0){
            if(nums1[l] > nums2[r]){
                nums1[now--] = nums1[l--];
            }else{
                nums1[now--] = nums2[r--];
            }
        }
        while(r >= 0){
            nums1[now--] = nums2[r--];
        }
    }
}

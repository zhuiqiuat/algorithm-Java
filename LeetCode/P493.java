public class P493 {

    static int[] tmp = new int[50001];

    int ans = 0;

    void merge(int[] nums,int l,int m,int r){
        int j = l;
        for(int i = m + 1;i <= r;i++){
            while(j <= m && nums[j] <= nums[i] * 2L){
                j++;
            }
            ans += m - j + 1;
        }
        int a = l;
        int b = m + 1;
        int c = l;
        while(a <= m && b <= r){
            if(nums[a] <= nums[b]){
                tmp[c++] = nums[a++];
            }else{
                tmp[c++] = nums[b++];
            }
        }
        while(a <= m){
            tmp[c++] = nums[a++];
        }
        while(b <= r){
            tmp[c++] = nums[b++];
        }
        for(int i = l;i <= r;i++){
            nums[i] = tmp[i];
        }
    }

    void mergeSort(int[] nums,int l,int r){
        if(l == r){
            return;
        }
        int m = (l + r) >> 1;
        mergeSort(nums,l,m);
        mergeSort(nums,m + 1,r);
        merge(nums,l,m,r);
    }

    public int reversePairs(int[] nums) {
        mergeSort(nums,0, nums.length - 1);
        return ans;
    }
}

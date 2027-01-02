import java.util.Arrays;

public class P1385 {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int ans = 0;
        Arrays.sort(arr2);
        for (int x : arr1) {
            int l = 0;
            int r = arr2.length - 1;
            int idx = r + 1;
            while(l <= r){
                int m = (l + r) / 2;
                if(arr2[m] >= x){
                    idx = m;
                    r = m - 1;
                }else{
                    l = m + 1;
                }
            }
            if((idx == 0 || x - arr2[idx - 1] > d) && (idx == arr2.length || arr2[idx] - x > d)){
                ans++;
            }

        }
        return ans;
    }
}

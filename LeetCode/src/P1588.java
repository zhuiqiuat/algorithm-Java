public class P1588 {
    public int sumOddLengthSubarrays(int[] arr) {
        int preo = 0;
        int prej = 0;
        int pre = 0;
        int ans = 0;
        for(int i = 0;i < arr.length;i++){
            pre += arr[i];
            if((i & 1) == 1){
                ans += ((i + 1) / 2) * pre - preo;
                prej += pre;
            }else{
                ans += (i / 2 + 1) * pre - prej;
                preo += pre;
            }
        }
        return ans;
    }
}

import java.util.Arrays;

public class P135 {
    public int candy(int[] ratings) {
        int pre = 1;
        int[] ans = new int[ratings.length];
        Arrays.fill(ans,1);
        for(int i = 1;i < ratings.length;i++){
            if(ratings[i] > ratings[i - 1]){
                pre++;
            }else{
                pre = 1;
            }
            ans[i] = Math.max(ans[i],pre);
        }
        int suf = 1;
        for(int i = ratings.length - 2;i >= 0;i--){
            if(ratings[i] > ratings[i + 1]){
                suf++;
            }else{
                suf = 1;
            }
            ans[i] = Math.max(ans[i],suf);
        }
        int ans2 = 0;
        for(int x : ans){
            ans2 += x;
        }
        return ans2;
    }
}

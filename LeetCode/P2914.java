public class P2914 {
    public int minChanges(String s) {
        int pre0 = 0;
        int pre1 = 0;
        int cnt0 = 0;
        int cnt1 = 0;
        for(int i = 1;i < s.length();i += 2){
            if(s.charAt(i - 1) == '0'){
                cnt0++;
            }else{
                cnt1++;
            }
            if(s.charAt(i) == '0'){
                cnt0++;
            }else{
                cnt1++;
            }
            pre0 = Math.min(pre0,pre1 + cnt0 - cnt1);
            pre1 = Math.min(pre1,pre0 + cnt1 - cnt0);
        }
        return Math.min(pre0 + cnt1,pre1 + cnt0);
    }
}

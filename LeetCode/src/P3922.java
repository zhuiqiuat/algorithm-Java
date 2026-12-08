public class P3922 {
    public int minFlips(String s) {
        if(s.length() < 3){
            return 0;
        }else{
            int cnt0 = 0;
            int cnt1 = 0;
            for(int i = 0;i < s.length();i++){
                if(s.charAt(i) == '1'){
                    cnt1++;
                }else{
                    cnt0++;
                }
            }
            if(cnt1 == 1 || (cnt1 == 2 && s.charAt(0) == '1' && s.charAt(s.length() - 1) == '1')){
                return 0;
            }
            int ans = Integer.MAX_VALUE;
            if(s.charAt(0) == '0' && s.charAt(s.length() - 1) == '0'){
                ans = Math.max(0,cnt1 - 1);
            }
            return Math.min(Math.min(cnt0,ans),Math.min(cnt1,cnt1 - (int) s.charAt(0) - (int) s.charAt(s.length() - 1) + ((int) '0') * 2));
        }
    }
}

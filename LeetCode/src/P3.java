public class P3 {

    public int lengthOfLongestSubstring(String s) {
        int l = 0;
        int ans = 0;
        boolean[] vist = new boolean[256];
        for(int r = 0;r < s.length();r++){
            char c = s.charAt(r);
            while(vist[c]){
                vist[s.charAt(l)] = false;
                l++;
            }
            vist[c] = true;
            ans = Math.max(ans,r - l + 1);
        }
        return ans;
    }

}

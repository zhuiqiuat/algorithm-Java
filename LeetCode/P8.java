public class P8 {
    public int myAtoi(String S) {
        char[] s = S.toCharArray();
        long ans = 0;
        int f = 1;
        boolean ok = false;
        for(char c : s){
            if(Character.isDigit(c)){
                ok = true;
                ans *= 10;
                ans += c - '0';
                if(ans * f < Integer.MIN_VALUE){
                    return Integer.MIN_VALUE;
                }
                if(ans * f > Integer.MAX_VALUE){
                    return Integer.MAX_VALUE;
                }
                continue;
            }
            if(ok){
                return (int) (f * ans);
            }
            if(c != ' '){
                ok = true;
                if(c == '-'){
                    f = -1;
                }else if(c == '+'){
                    f = 1;
                }else{
                    return 0;
                }
            }
        }
        return (int) (f * ans);
    }
}

public class P1796 {
    public int secondHighest(String S) {
        char[] s = S.toCharArray();
        int max = -1;
        int max2 = -1;
        for(char C : s){
            if(!Character.isDigit(C)){
                continue;
            }
            int c = C - '0';
            if(c > max){
                max2 = max;
                max = c;
            }else if(c != max && c > max2){
                max2 = c;
            }
        }
        return max2;
    }
}

public class P2060 {
    public boolean possiblyEquals(String s1, String s2) {
        boolean[][][] vist = new boolean[s1.length() + 1][s2.length() + 1][2001];
        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();
        return dfs(0,0,0,c1,c2,vist);
    }

    boolean dfs(int i,int j,int d,char[] s1,char[] s2,boolean[][][] vist){
        if(i > s1.length || j > s2.length){
            return false;
        }
        if(s1.length == i && s2.length == j){
            return d == 0;
        }
        if(vist[i][j][d + 1000]){
            return false;
        }
        vist[i][j][d + 1000] = true;
        if(i < s1.length && Character.isDigit(s1[i])){
            int now = 0;
            for(int r = i;r < s1.length;r++){
                if(!Character.isDigit(s1[r])){
                    break;
                }
                now *= 10;
                now += s1[r] - '0';
                if(dfs(r + 1,j,d + now,s1,s2,vist)){
                    return true;
                }
            }
            return false;
        }
        if(j < s2.length && Character.isDigit(s2[j])){
            int now = 0;
            for(int r = j;r < s2.length;r++){
                if(!Character.isDigit(s2[r])){
                    break;
                }
                now *= 10;
                now += s2[r] - '0';
                if(dfs(i,r + 1,d - now,s1,s2,vist)){
                    return true;
                }
            }
            return false;
        }
        if(d > 0){
            if(j >= s2.length){
                return false;
            }
            if(dfs(i,j + 1,d - 1,s1,s2,vist)){
                return true;
            }
        }else if(d < 0){
            if(i >= s1.length){
                return false;
            }
            if(dfs(i + 1,j,d + 1,s1,s2,vist)){
                return true;
            }
        }else{
            if(i >= s1.length || j >= s2.length){
                return false;
            }
            if(s1[i] != s2[j]){
                return false;
            }else{
                if(dfs(i + 1,j + 1,d,s1,s2,vist)){
                    return true;
                }
            }
        }
        return false;
    }
}

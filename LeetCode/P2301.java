import java.util.HashSet;
import java.util.Set;

public class P2301 {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Set<String> st = new HashSet<>();
        for(int i = 0;i < mappings.length;i++){
            st.add(mappings[i][0] + "" + mappings[i][1]);
        }
        for(int i = 0;i + sub.length() - 1 < s.length();i++){
            boolean ok = true;
            for(int j = 0;j < sub.length();j++){
                if(s.charAt(i + j) != sub.charAt(j)){
                    if(!st.contains(sub.charAt(j) + "" + s.charAt(i + j))){
                        ok = false;
                        break;
                    }
                }
            }
            if(ok){
                return true;
            }
        }
        return false;
    }
}

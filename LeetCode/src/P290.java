import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class P290 {
    public boolean wordPattern(String pattern, String s) {
        String[] sp = s.split(" ");
        if(sp.length != pattern.length()){
            return false;
        }
        Map<Character, Set<String>> mp = new HashMap<>();
        Map<String, Set<Character>> mp2 = new HashMap<>();
        for(int i = 0;i < pattern.length();i++){
            mp.putIfAbsent(pattern.charAt(i),new HashSet<>());
            mp2.putIfAbsent(sp[i],new HashSet<>());
            mp.get(pattern.charAt(i)).add(sp[i]);
            mp2.get(sp[i]).add(pattern.charAt(i));
        }
        for(char c : mp.keySet()){
            if(mp.get(c).size() > 1){
                return false;
            }
        }
        for(String s1 : mp2.keySet()){
            if(mp2.get(s1).size() > 1){
                return false;
            }
        }
        return true;
    }
}

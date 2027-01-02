import java.util.*;

public class P2053 {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> last = new HashMap<>();
        int[] suf = new int[arr.length];
        Arrays.fill(suf,-1);
        for(int i = arr.length - 1;i >= 0;i--){
            if(last.containsKey(arr[i])){
                suf[i] = last.get(arr[i]);
            }
            last.put(arr[i],i);
        }
        Set<String> st = new HashSet<>();
        int now = 0;
        for(int i = 0;i < arr.length;i++){
            if(!st.contains(arr[i]) && suf[i] == -1){
                now++;
                if(now == k){
                    return arr[i];
                }
            }
            st.add(arr[i]);
        }
        return "";
    }
}

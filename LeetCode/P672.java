import java.util.HashSet;
import java.util.Set;

public class P672 {
    public int flipLights(int n, int presses) {
        Set<Integer> state = new HashSet<>();
        n = Math.min(n,6);
        for(int i = 0;i < (1 << 4);i++){
            int cnt = 0;
            for(int j = 0;j < 4;j++){
                if((i >> j & 1) == 1){
                    cnt++;
                }
            }
            if(cnt > presses || (cnt - presses) % 2 != 0){
                continue;
            }
            int now = 0;
            if((i & 1) == 1){
                for(int j = 0;j < n;j++){
                    now ^= 1 << j;
                }
            }
            if(((i >> 1) & 1) == 1){
                for(int j = 1;j < n;j += 2){
                    now ^= 1 << j;
                }
            }
            if(((i >> 2) & 1) == 1){
                for(int j = 0;j < n;j += 2){
                    now ^= 1 << j;
                }
            }
            if(((i >> 3) & 1) == 1){
                for(int j = 0;j < n;j += 3){
                    now ^= 1 << j;
                }
            }
            state.add(now);
        }
        return state.size();
    }
}

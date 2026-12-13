import java.util.Arrays;

public class P881 {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int ans = 0;
        int l = 0;
        int r = people.length - 1;
        while(l <= r){
            if(people[l] + people[r] <= limit){
                l++;
            }
            ans++;
            r--;
        }
        return ans;
    }
}

public class P3561 {

    static int[] st = new int[100000];

    int r = 0;

    public String resultingString(String s) {
        for(int i = 0;i < s.length();i++){
            int idx = s.charAt(i) - 'a';
            if(r > 0){
                int idx1 = (idx + 1) % 26;
                int idx2 = (idx - 1 + 26) % 26;
                if(st[r - 1] == idx1 || st[r - 1] == idx2){
                    r--;
                    continue;
                }
            }
            st[r++] = idx;
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0;i < r;i++){
            sb.append((char) (st[i] + 'a'));
        }
        return sb.toString();
    }
}

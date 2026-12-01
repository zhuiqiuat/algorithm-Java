import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class P3901 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        PrintWriter pw = new PrintWriter(System.out);
        st.nextToken();
        int n = (int) st.nval;
        st.nextToken();
        int q = (int) st.nval;
        int[] a = new int[n + 1];
        int[] color = new int[n + 1];
        for(int i = 1;i <= n;i++){
            st.nextToken();
            a[i] = (int) st.nval;
        }
        List<int[]>[] qu = new List[n + 1];
        for(int i = 1;i <= n;i++){
            qu[i] = new ArrayList<>();
        }
        for(int i = 0;i < q;i++){
            st.nextToken();
            int l = (int) st.nval;
            st.nextToken();
            int r = (int) st.nval;
            qu[r].add(new int[] {l,i});
        }
        int ok = 1;
        boolean[] ans = new boolean[q];
        for(int i = 1;i <= n;i++){
            int c = a[i];
            ok = Math.max(ok,color[c] + 1);
            color[c] = i;
            for(int j = 0;j < qu[i].size();j++){
                int l = qu[i].get(j)[0];
                int idx = qu[i].get(j)[1];
                if(l >= ok){
                    ans[idx] = true;
                }
            }
        }
        for(boolean b : ans){
            pw.println(b ? "Yes" : "No");
        }
        pw.flush();
        pw.close();
        br.close();
    }
}

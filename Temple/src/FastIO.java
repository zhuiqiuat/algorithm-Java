import java.io.*;

public class FastIO {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StreamTokenizer st = new StreamTokenizer(br);

    PrintWriter pw = new PrintWriter(System.out);

    public int nextInt() {
        try {
            st.nextToken();
            return (int) st.nval;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public void print(int x) {
        pw.print(x);
    }

    public void println(int x) {
        pw.println(x);
    }

    public void close() throws IOException {
        br.close();
        pw.flush();
        pw.close();
    }
}

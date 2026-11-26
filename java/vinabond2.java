import java.io.*;
import java.math.*;
import java.util.*;

public class vinabond2 {
    private static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    private static StringTokenizer st = new StringTokenizer("");
    private static String next() {
        while(!st.hasMoreTokens()) {
            try {
                st = new StringTokenizer(br.readLine());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return st.nextToken();
    }
    private static int nextInt() {
        return Integer.parseInt(next());
    }
    public static void main(String[] args) throws IOException {
        StringBuilder sb = new StringBuilder();
        int n = nextInt(), q = nextInt();
        int[] r = new int[n + 1], s = new int[n + 1];
        for(int i = 1; i <= n; i++) {
            r[i] = i;
            s[i] = 1;
        }
        while(q-- > 0) {
            int t = nextInt(), x = nextInt();
            while(x != r[x]) {
                r[x] = r[r[x]];
                x = r[x];
            }
            if(t == 2) {
                sb.append(" " + s[x] + "\n");
                continue;
            }
            int y = nextInt();
            while(y != r[y]) {
                r[y] = r[r[y]];
                y = r[y];
            }
            if(x == y)
                continue;
            if(s[x] >= s[y]) {
                r[y] = x;
                s[x] += s[y];
            }
            else {
                r[x] = y;
                s[y] += s[x];
            }
        }
        System.out.print(sb);
    }
}
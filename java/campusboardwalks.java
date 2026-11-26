import java.io.*;
import java.math.*;
import java.util.*;

public class campusboardwalks {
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
        int n = nextInt(), s = nextInt(), b = nextInt(), t = 0;
        int[] r = new int[n + 1];
        for(int i = 1; i < n; i++)
            r[i] = i;
        while(s-- > 0)
            n += join(nextInt(), nextInt(), r);
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> Integer.compare(x[2], y[2]));
        while(b-- > 0)
            pq.add(new int[] {nextInt(), nextInt(), nextInt()});
        while(!pq.isEmpty() && n > 1) {
            int[] c = pq.poll();
            if(join(c[0], c[1], r) == -1) {
                t += c[2];
                n--;
            }
        }
        sb.append(n > 1 ? "more boardwalks needed!" : t);
        System.out.print(sb);
    }
    private static int join(int a, int b, int[] r) {
        while(a != r[a]) {
            r[a] = r[r[a]];
            a = r[a];
        }
        while(b != r[b]) {
            r[b] = r[r[b]];
            b = r[b];
        }
        if(a != b) {
            r[b] = a;
            return -1;
        }
        return 0;
    }
}
import java.io.*;
import java.math.*;
import java.util.*;

public class expectedflightdelay {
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
        int m = nextInt(), s = m, n = 0;
        double pd = nextInt() / 100.0, pe = nextInt() / 100.0, p = nextInt() / 100.0, c = 0;
        while(c < p) {
            m = m == 1 ? 7 : m - 1;
            n++;
            double pc = (m == 1 || m == 7) ? pe : pd;
            c = pc + (1 - pc) * c;
        }
        String[] a = {"", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
        sb.append("Try to leave on " + a[m] + ", " + n + " day" + (n > 1 ? "s" : "") + " before the " + a[s] + " meeting.");
        System.out.print(sb);
    }
}
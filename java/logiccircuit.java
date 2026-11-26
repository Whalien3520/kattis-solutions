import java.io.*;
import java.math.*;
import java.util.*;

public class logiccircuit {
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
        boolean a = nextInt() == 1, b = nextInt() == 1, c = nextInt() == 1;
        sb.append(((a && !b) || (!a && c)) ? 1 : 0);
        System.out.print(sb);
    }
}
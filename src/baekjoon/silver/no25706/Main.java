package baekjoon.silver.no25706;

import java.io.*;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    public static void main(String[] args) throws IOException {
        int n = Integer.parseInt(br.readLine());
        int[] h = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            h[i] = Integer.parseInt(st.nextToken());
        }

        int[] dp = new int[n];
        for(int i = n-1; i >= 0; i--) {
            if(i+h[i]+1 >= n) dp[i] = 1;
            else dp[i] = 1 + dp[i+h[i]+1];
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++) {
            sb.append(dp[i]).append(" ");
        }
        bw.write(sb.toString().trim());

        br.close();
        bw.flush();
        bw.close();
    }
}

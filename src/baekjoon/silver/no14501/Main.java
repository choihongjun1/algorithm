package baekjoon.silver.no14501;

import java.io.*;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    public static void main(String[] args) throws IOException {
        int n = Integer.parseInt(br.readLine());
        int[] time = new int[n];
        int[] profit = new int[n];
        for(int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            time[i] = Integer.parseInt(st.nextToken());
            profit[i] = Integer.parseInt(st.nextToken());
        }

        int[] dp = new int[n+1];
        for(int i = n-1; i >= 0; i--) {
            if(i+time[i] <= n) dp[i] = Math.max(dp[i+1], dp[i+time[i]] + profit[i]);
            else dp[i] = dp[i+1];
        }

        bw.write(dp[0] + "\n");

        br.close();
        bw.flush();
        bw.close();
    }
}

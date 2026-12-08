package baekjoon.silver.no2775;

import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    public static void main(String[] args) throws IOException {
        int[][] dp = new int[15][15];
        for(int n = 1; n < dp[0].length; n++) {
            dp[0][n] = n;
        }

        for(int k = 1; k < dp.length; k++) {
            for(int n = 1; n  < dp[k].length; n++) {
                dp[k][n] = dp[k-1][n] + dp[k][n-1];
            }
        }

        int t = Integer.parseInt(br.readLine());
        for(int i = 0; i < t; i++) {
            int k = Integer.parseInt(br.readLine());
            int n = Integer.parseInt(br.readLine());
            bw.write(dp[k][n] + "\n");
        }

        br.close();
        bw.flush();
        bw.close();
    }
}

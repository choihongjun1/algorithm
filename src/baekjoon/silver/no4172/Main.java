package baekjoon.silver.no4172;

import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    public static void main(String[] args) throws IOException {
        int[] dp = new int[1000001];
        dp[0] = 1;
        for(int i = 1; i < dp.length; i++) {
            dp[i] = dp[(int)(i-Math.sqrt(i))] + dp[(int)Math.log(i)] + dp[(int)(i * Math.sin(i) * Math.sin(i))];
            dp[i] %= 1000000;
        }

        int n = Integer.parseInt(br.readLine());
        while(n != -1) {
            bw.write(dp[n] + "\n");
            n = Integer.parseInt(br.readLine());
        }

        br.close();
        bw.flush();
        bw.close();
    }
}

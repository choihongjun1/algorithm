package baekjoon.silver.no21600;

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
        dp[0] = 1;
        int max = 1;
        for(int i = 1; i < n; i++) {
            if(h[i] > dp[i-1]) {
                dp[i] = dp[i-1] + 1;
            }
            else {
                dp[i] = h[i];
            }
            max = Math.max(max, dp[i]);
        }

        bw.write(max + "\n");

        br.close();
        bw.flush();
        bw.close();
    }
}

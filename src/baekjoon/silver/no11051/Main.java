package baekjoon.silver.no11051;

import java.io.*;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        int[][] comb = new int[n+1][n+1];
        comb[0][0] = 1;

        for(int i = 1; i <= n; i++) {
            comb[i][0] = 1;
            comb[i][i] = 1;
            for(int j = 1; j < i; j++) {
                comb[i][j] = comb[i-1][j-1] + comb[i-1][j];
                comb[i][j] %= 10007;
            }
        }

        bw.write(comb[n][k] + "\n");

        br.close();
        bw.flush();
        bw.close();
    }
}

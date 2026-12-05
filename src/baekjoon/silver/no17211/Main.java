package baekjoon.silver.no17211;

import java.io.*;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int mood = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        double gg = Double.parseDouble(st.nextToken());
        double gb = Double.parseDouble(st.nextToken());
        double bg = Double.parseDouble(st.nextToken());
        double bb = Double.parseDouble(st.nextToken());

        double[] g = new double[n+1];
        double[] b = new double[n+1];
        g[0] = 1 - mood;
        b[0] = mood;

        for(int i = 1; i <= n; i++) {
            g[i] = g[i-1] * gg + b[i-1] * bg;
            b[i] = b[i-1] * bb + g[i-1] * gb;
        }

        bw.write(Math.round(g[n] * 1000) + "\n");
        bw.write(Math.round(b[n] * 1000) + "\n");

        br.close();
        bw.flush();
        bw.close();
    }
}

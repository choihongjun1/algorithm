package baekjoon.bronze.no5341;

import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    public static void main(String[] args) throws IOException {
        int n = Integer.parseInt(br.readLine());
        while(n != 0) {
            bw.write(n*(n+1)/2 + "\n");
            n = Integer.parseInt(br.readLine());
        }
        br.close();
        bw.flush();
        bw.close();
    }
}

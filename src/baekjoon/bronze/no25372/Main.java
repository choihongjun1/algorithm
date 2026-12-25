package baekjoon.bronze.no25372;

import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    public static void main(String[] args) throws IOException {
        int n = Integer.parseInt(br.readLine());
        for(int i = 0; i < n; i++) {
            String s = br.readLine();
            if(s.length() >= 6 && s.length() <= 9) bw.write("yes\n");
            else bw.write("no\n");
        }

        br.close();
        bw.flush();
        bw.close();
    }
}

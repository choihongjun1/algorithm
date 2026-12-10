package baekjoon.bronze.no5532;

import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    public static void main(String[] args) throws IOException {
        int l = Integer.parseInt(br.readLine());
        int a = Integer.parseInt(br.readLine());
        int b = Integer.parseInt(br.readLine());
        int c = Integer.parseInt(br.readLine());
        int d = Integer.parseInt(br.readLine());

        int math = b / d;
        if(b % d > 0) math++;
        int kor = a / c;
        if(a % c > 0) kor++;

        bw.write(l - Math.max(math, kor) + "\n");

        br.close();
        bw.flush();
        bw.close();
    }
}

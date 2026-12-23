package baekjoon.silver.no2491;

import java.io.*;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    public static void main(String[] args) throws IOException {
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int inc = 1;
        int dec = 1;
        int max = 1;
        for(int i = 1; i < n; i++) {
            if(arr[i] > arr[i-1]) {
                inc++;
                dec = 1;
            }
            else if(arr[i] < arr[i-1]) {
                dec++;
                inc = 1;
            }
            else {
                inc++;
                dec++;
            }

            max = Math.max(max, Math.max(inc, dec));
        }

        bw.write(max + "\n");

        br.close();
        bw.flush();
        bw.close();
    }
}
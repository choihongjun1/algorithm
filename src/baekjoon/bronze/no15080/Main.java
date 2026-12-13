package baekjoon.bronze.no15080;

import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int start = toSeconds(br.readLine());
        int end = toSeconds(br.readLine());

        int result = end - start;
        if (result < 0) result += 86400;

        System.out.println(result);
    }

    static int toSeconds(String time) {
        String[] arr = time.split(":");

        int h = Integer.parseInt(arr[0].trim());
        int m = Integer.parseInt(arr[1].trim());
        int s = Integer.parseInt(arr[2].trim());

        return h * 3600 + m * 60 + s;
    }
}

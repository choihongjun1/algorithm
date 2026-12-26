package baekjoon.bronze.no34691;

import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    public static void main(String[] args) throws IOException {
        String q = br.readLine();
        while(!q.equals("end")) {
            if(q.equals("animal")) bw.write("Panthera tigris\n");
            else if(q.equals("tree")) bw.write("Pinus densiflora\n");
            else bw.write("Forsythia koreana\n");
            q = br.readLine();
        }

        br.close();
        bw.flush();
        bw.close();
    }
}

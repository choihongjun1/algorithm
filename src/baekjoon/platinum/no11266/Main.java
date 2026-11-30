package baekjoon.platinum.no11266;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    static int order = 0;
    static int[] pre;
    static int[] low;
    static boolean[] isCut;
    static List<Integer>[] graph;

    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        int v = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());
        pre = new int[v+1];
        low = new int[v+1];
        isCut = new boolean[v+1];
        graph = new List[v+1];
        for(int i = 1; i <= v; i++) graph[i] = new ArrayList<>();

        for(int i = 0; i < e; i++) {
            st = new StringTokenizer(br.readLine());
            int u1 = Integer.parseInt(st.nextToken());
            int u2 = Integer.parseInt(st.nextToken());
            graph[u1].add(u2);
            graph[u2].add(u1);
        }

        for(int i = 1; i <= v; i++) {
            if(pre[i] == 0) {
                dfs(i, -1);
            }
        }

        StringBuilder sb = new StringBuilder();
        int cut = 0;
        for(int i = 1; i <= v; i++) {
            if(isCut[i]) {
                cut++;
                sb.append(i).append(" ");
            }
        }

        bw.write(cut + "\n");
        bw.write(sb.toString().trim());

        br.close();
        bw.flush();
        bw.close();
    }

    static void dfs(int v, int parent) {
        pre[v] = ++order;
        low[v] = pre[v];
        int children = 0;

        for(int next : graph[v]) {
            if(next == parent) continue;

            if(pre[next] == 0) {
                children++;
                dfs(next, v);

                low[v] = Math.min(low[v], low[next]);

                if(parent != -1 && low[next] >= pre[v]) {
                    isCut[v] = true;
                }

            } else {
                low[v] = Math.min(low[v], pre[next]);
            }
        }

        if(parent == -1 && children >= 2) {
            isCut[v] = true;
        }
    }
}

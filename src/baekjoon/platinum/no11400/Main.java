package baekjoon.platinum.no11400;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    static int order = 0;
    static int[] pre;
    static int[] low;
    static List<Integer>[] isCut;
    static List<Integer>[] graph;

    public static void main(String[] args) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        int v = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());
        pre = new int[v+1];
        low = new int[v+1];
        isCut = new List[v+1];
        graph = new List[v+1];
        for(int i = 1; i <= v; i++) {
            graph[i] = new ArrayList<>();
            isCut[i] = new ArrayList<>();
        }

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
            Collections.sort(isCut[i]);
            for(int j : isCut[i]) {
                cut++;
                sb.append(i).append(" ").append(j).append("\n");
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

        for(int next : graph[v]) {
            if(next == parent) continue;

            if(pre[next] == 0) {
                dfs(next, v);

                low[v] = Math.min(low[v], low[next]);

                if(low[next] > pre[v]) {
                    isCut[Math.min(v, next)].add(Math.max(v, next));
                }

            } else {
                low[v] = Math.min(low[v], pre[next]);
            }
        }
    }
}


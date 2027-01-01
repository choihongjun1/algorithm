package baekjoon.silver.no27495;

import java.io.*;
import java.util.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

    public static void main(String[] args) throws IOException {
        String[][] board = new String[9][9];
        for (int r = 0; r < 9; r++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int c = 0; c < 9; c++) {
                board[r][c] = st.nextToken();
            }
        }

        TreeMap<String, List<String>> map = new TreeMap<>();
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (r / 3 == 1 && c / 3 == 1) continue;
                if (r % 3 == 1 && c % 3 == 1) continue;

                int mr = (r / 3) * 3 + 1;
                int mc = (c / 3) * 3 + 1;
                String goal = board[mr][mc];

                if (!map.containsKey(goal)) {
                    map.put(goal, new ArrayList<>());
                }
                map.get(goal).add(board[r][c]);
            }
        }

        int x = 1;
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            bw.write("#" + x + ". " + entry.getKey() + "\n");
            List<String> subGoals = entry.getValue();
            Collections.sort(subGoals);
            int y = 1;
            for (String subGoal : subGoals) {
                bw.write("#" + x + "-" + y + ". " + subGoal + "\n");
                y++;
            }
            x++;
        }
        bw.flush();
        bw.close();
        br.close();
    }
}
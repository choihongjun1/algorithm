package baekjoon.silver.no3407;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        Set<String> set = new HashSet<>(Arrays.asList(
                "h", "he",
                "li", "be", "b", "c", "n", "o", "f", "ne",
                "na", "mg", "al", "si", "p", "s", "cl", "ar",
                "k", "ca", "sc", "ti", "v", "cr", "mn", "fe",
                "co", "ni", "cu", "zn", "ga", "ge", "as", "se",
                "br", "kr",
                "rb", "sr", "y", "zr", "nb", "mo", "tc", "ru",
                "rh", "pd", "ag", "cd", "in", "sn", "sb", "te",
                "i", "xe",
                "cs", "ba", "hf", "ta", "w", "re", "os", "ir",
                "pt", "au", "hg", "tl", "pb", "bi", "po", "at", "rn",
                "fr", "ra", "rf", "db", "sg", "bh", "hs", "mt",
                "ds", "rg", "cn", "fl", "lv",
                "la", "ce", "pr", "nd", "pm", "sm", "eu", "gd",
                "tb", "dy", "ho", "er", "tm", "yb", "lu",
                "ac", "th", "pa", "u", "np", "pu", "am", "cm",
                "bk", "cf", "es", "fm", "md", "no", "lr"
        ));

        int t = Integer.parseInt(br.readLine());

        for(int x = 0; x < t; x++) {
            String s = br.readLine();
            int length = s.length();
            boolean[] dp = new boolean[length+1];
            dp[0] = true;

            for (int i = 1; i <= length; i++) {
                if (dp[i - 1] && set.contains(s.substring(i - 1, i))) {
                    dp[i] = true;
                }

                if (i >= 2 && dp[i - 2] && set.contains(s.substring(i - 2, i))) {
                    dp[i] = true;
                }
            }

            bw.write(dp[length] ? "YES\n" : "NO\n");
        }

        bw.flush();
        bw.close();
        br.close();
    }
}
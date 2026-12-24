package baekjoon.bronze.no33612;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int month = 7 + (N - 1) * 7;
        int year = 2024 + month / 12;

        System.out.println(year + " " + (month % 12 + 1));
    }
}

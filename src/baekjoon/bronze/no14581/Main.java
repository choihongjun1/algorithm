package baekjoon.bronze.no14581;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String id = ":" + sc.nextLine() + ":";
        String fan = ":fan:";
        System.out.println(fan.repeat(3));
        System.out.println(fan + id + fan);
        System.out.println(fan.repeat(3));
    }
}

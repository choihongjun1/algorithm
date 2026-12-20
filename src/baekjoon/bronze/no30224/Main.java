package baekjoon.bronze.no30224;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean divisible = n % 7 == 0;
        boolean contain = String.valueOf(n).contains("7");

        if(divisible && contain) System.out.println(3);
        else if(contain) System.out.println(2);
        else if(divisible) System.out.println(1);
        else System.out.println(0);
    }
}

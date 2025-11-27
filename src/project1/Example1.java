package project1;

import java.util.Scanner;

public class Example1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите число:");
        int n = in.nextInt();
        if (n % 3 == 0) {
            System.out.println(n + " делится на 3");
        } else {
            System.out.println(n + " не делится на 3");
        }

        in.close();
    }
}
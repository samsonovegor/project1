package project1;

import java.util.Scanner;

public class Example4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите число:");
        int n = in.nextInt();
        if (n >= 5 && n <= 10) {
            System.out.println("В диапазоне");
        } else {
            System.out.println("Не в диапазоне");
        }
        in.close();
    }
}
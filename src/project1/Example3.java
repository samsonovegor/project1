package project1;

import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите число:");
        int n = in.nextInt();
        if (n % 4 == 0 && n >= 10) {
            System.out.println("Условие выполняется");
        } else {
            System.out.println("Условие НЕ выполняется");
        }
        in.close();
    }
}
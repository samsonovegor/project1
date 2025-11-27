package project1;

import java.util.Scanner;

public class Example5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите число:");
        int n = in.nextInt();
        int thousands = Math.abs(n) / 1000 % 10;
        System.out.println("Количество тысяч: " + thousands);
        in.close();
    }
}
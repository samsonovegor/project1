package project1;

import java.util.Scanner;

public class Example2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите число:");
        int n = in.nextInt();
        int r5 = n % 5;
        int r7 = n % 7; 
        if (r5 == 2 && r7 == 1) {
            System.out.println("Число удовлетворяет условиям.");
        } else {
            System.out.println("Число НЕ удовлетворяет условиям.");
        }
        in.close();
    }
}
package com.company.app;

import java.util.Scanner;

public class BiggestOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (a > b) {
            System.out.println("Biggest number is: " + a);
        } else if (b > a) {
            System.out.println("Biggest number is: " + b);
        } else {
            System.out.println("Both numbers are equal");
        }

        sc.close();
    }
}

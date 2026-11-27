package CRT_classes;

import java.util.Scanner;

public class BiggestTotal {

    static void calculate(int a, int b) {

        int biggest = (a > b) ? a : b;
        int total = a + b;

        System.out.println("Biggest = " + biggest);
        System.out.println("Total = " + total);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        calculate(a, b);
    }
}
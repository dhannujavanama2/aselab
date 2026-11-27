package Basics;

import java.util.Scanner;

public class area_perimeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double l = sc.nextDouble();
        double b = sc.nextDouble();
        System.out.println(l * b);
        System.out.println(2 *(l+b));
    }
}

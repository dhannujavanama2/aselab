package Basics;

import java.util.Scanner;

public class SimpleTask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        int age = sc.nextInt();
        String collageName = sc.next();
        double percentage = sc.nextDouble();
        char grade = sc.next().charAt(0);

        System.out.println("name :" + name);
        System.out.println("age:" + age);
        System.out.println("collageName :" + collageName);
        System.out.println("percentage:" + percentage);
        System.out.println("grade:" + grade);

    }

}

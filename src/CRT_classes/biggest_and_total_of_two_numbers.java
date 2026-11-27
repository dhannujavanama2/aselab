//take input 2 numbers find the biggest of the biggest of the 2 and total of 2.
package CRT_classes;
import java.util.Scanner;

public class biggest_and_total_of_two_numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int total = a + b;
        System.out.println(total);
        if(a > b){
            System.out.println(a);
        }
        else{
            System.out.println(b);
        }
    }
}

import java.util.Scanner;

class DigitCount {

    static int countDigits(int n) {

        int count = 0;

        while (n > 0) {

            int digit = n % 10;
            n = n / 10;

            count++;
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        System.out.println("Number of digits: " + countDigits(n));
    }
}
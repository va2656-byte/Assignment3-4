import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number, sum = 0, digit;
        int originalNumber;

        System.out.print("Enter a number: ");
        number = sc.nextInt();

        originalNumber = number;

        while (originalNumber != 0) {
            digit = originalNumber % 10;
            sum = sum + digit;
            originalNumber = originalNumber / 10;
        }

        if (number % sum == 0)
            System.out.println(number + " is a Harshad Number.");
        else
            System.out.println(number + " is Not a Harshad Number.");

        sc.close();
    }
}


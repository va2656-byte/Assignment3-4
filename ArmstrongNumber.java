import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number;
        int sum = 0;
        int originalNumber;

        System.out.print("Enter a number: ");
        number = sc.nextInt();

        originalNumber = number;

        while (originalNumber != 0) {

            int digit = originalNumber % 10;

            sum = sum + (digit * digit * digit);

            originalNumber = originalNumber / 10;
        }

        if (number == sum)
            System.out.println(number + " is an Armstrong Number.");
        else
            System.out.println(number + " is not an Armstrong Number.");

        sc.close();
    }
}

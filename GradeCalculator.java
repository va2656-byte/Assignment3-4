import java.util.Scanner;

class GreatestFactorForLoop {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number = input.nextInt();
        int greatestFactor = 1;

        if (number > 1) {

            for (int counter = number - 1; counter >= 1; counter--) {

                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
            }

            System.out.println("The greatest factor is " + greatestFactor);

        } else {
            System.out.println("Invalid Input");
        }
    }
}

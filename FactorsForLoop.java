import java.util.Scanner;

class FactorsForLoop {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number > 0) {

            for (int counter = 1; counter < number; counter++) {

                if (number % counter == 0) {
                    System.out.println(counter);
                }
            }

        } else {
            System.out.println("The number is not a Positive Integer");
        }
    }
}

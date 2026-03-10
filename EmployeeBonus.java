class EmployeeBonus {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double salary = input.nextDouble();
        int yearsOfService = input.nextInt();

        double bonusPercentage = 0.05;
        double bonusAmount = 0.0;

        if (yearsOfService > 5) {
            bonusAmount = salary * bonusPercentage;
        }

        System.out.println("The bonus amount is " + bonusAmount);
    }
}


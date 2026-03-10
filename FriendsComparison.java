import java.util.Scanner;

class FriendsComparison {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int amarAge = input.nextInt();
        int akbarAge = input.nextInt();
        int anthonyAge = input.nextInt();

        double amarHeight = input.nextDouble();
        double akbarHeight = input.nextDouble();
        double anthonyHeight = input.nextDouble();

        String youngestFriend = "";
        String tallestFriend = "";

        int minimumAge = Math.min(amarAge, Math.min(akbarAge, anthonyAge));
        double maximumHeight = Math.max(amarHeight, Math.max(akbarHeight, anthonyHeight));

        if (minimumAge == amarAge) {
            youngestFriend = "Amar";
        } else if (minimumAge == akbarAge) {
            youngestFriend = "Akbar";
        } else {
            youngestFriend = "Anthony";
        }

        if (maximumHeight == amarHeight) {
            tallestFriend = "Amar";
        } else if (maximumHeight == akbarHeight) {
            tallestFriend = "Akbar";
        } else {
            tallestFriend = "Anthony";
        }

        System.out.println("The youngest friend is " + youngestFriend);
        System.out.println("The tallest friend is " + tallestFriend);
    }
}


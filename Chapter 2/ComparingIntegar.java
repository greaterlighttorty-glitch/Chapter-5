import java.util.Scanner;

public class ComparingIntegar {
        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            System.out.print("Enter an integer: ");
            int number = input.nextInt();

            int square = number * number;

            System.out.println("Number greater than 100: " + (number > 100));
            System.out.println("Number equal to 100: " + (number == 100));
            System.out.println("Number not equal to 100: " + (number != 100));
            System.out.println("Number less than 100: " + (number < 100));

            System.out.println("Square greater than 100: " + (square > 100));
            System.out.println("Square equal to 100: " + (square == 100));
            System.out.println("Square not equal to 100: " + (square != 100));
            System.out.println("Square less than 100: " + (square < 100));

            input.close();
        }

}

import java.util.Scanner;

public class Smallest {
        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            System.out.print("Enter three integers: ");
            int number1 = input.nextInt();
            int number2 = input.nextInt();
            int number3 = input.nextInt();

            int sum = number1 + number2 + number3;
            int average = sum / 3;
            int product = number1 * number2 * number3;

            int smallest = number1;
            int largest = number1;

            if (number2 < smallest)
                smallest = number2;

            if (number3 < smallest)
                smallest = number3;

            if (number2 > largest)
                largest = number2;

            if (number3 > largest)
                largest = number3;

            System.out.println("Sum: " + sum);
            System.out.println("Average: " + average);
            System.out.println("Product: " + product);
            System.out.println("Smallest: " + smallest);
            System.out.println("Largest: " + largest);

        }

}

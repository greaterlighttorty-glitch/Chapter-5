import java.util.Scanner;

public class Arithmetic {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            System.out.print("Enter first integer: ");
            int firstNumber = input.nextInt();

            System.out.print("Enter second integer: ");
            int secondNumber = input.nextInt();

            int firstSquare = firstNumber * firstNumber;
            int secondSquare = secondNumber * secondNumber;

            int sumOfSquares = firstSquare + secondSquare;
            int differenceOfSquares = firstSquare - secondSquare;

            System.out.println("Square of first number: " + firstSquare);
            System.out.println("Square of second number: " + secondSquare);
            System.out.println("Sum of squares: " + sumOfSquares);
            System.out.println("Difference of squares: " + differenceOfSquares);


        }
}


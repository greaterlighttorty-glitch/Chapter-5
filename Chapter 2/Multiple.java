import java.util.Scanner;
public class Multiple {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter NUmber: ");
        int first = input.nextInt();
        int second = input.nextInt();

        if (first * 3 % (second * 2) == 0){
            System.out.println("It is a multiple");
        }
        else{
            System.out.println("It is not a multiple");
        }
    }
}

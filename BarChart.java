import java .util.Scanner;
public class BarChart{
    public  static void main (String[] args ){
    Scanner input = new Scanner(System.in);
    for(int count= 0; count <=5; count++){
    System.out.print("Enter numberOne: ");
    int number = input.nextInt();
    if (number < 1 || number > 30){
        System.out.print("Invalid number");
}

    else {
        for (int counter = 1; counter <= number; counter++){
            System.out.println("*");
}
}

    }

    }


}

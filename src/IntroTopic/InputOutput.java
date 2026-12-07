package IntroTopic;
import java.util.Scanner;
public class InputOutput {
    public static void main(String[] args) {
        System.out.println("number");
        System.out.println("val");
        int num = 5;
        System.out.println("number is " + num);
        System.out.println("enter a number = ");
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();
        System.out.println("your entered number is = " + number);

        System.out.println("enter a float number = ");

        float MyFloat = input.nextFloat();
        System.out.println("your float number is = " + MyFloat);

        System.out.println("enter your double number = ");

        double MyDouble =  input.nextDouble();
        System.out.println("your double number is = ");


    }
}

package IntroTopic;
import java.util.Scanner;

public class IfElse {

    public static void main(String[] args) {

        String username;
        String password = "Smit";
        Scanner sc = new Scanner(System.in);
        System.out.println("enter username = ");
        username = sc.next();
        System.out.println("enter password = ");
        password = sc.next();

        if(password == "Smit") {
            System.out.println("shows screen");
        }
        else{
            System.out.println("dont show screen");
        }

    }


}

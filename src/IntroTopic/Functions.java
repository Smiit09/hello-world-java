package IntroTopic;

public class Functions {

    public static void main(String[] args) {

        System.out.println("good morning!");
        Greetingcustomers();
        System.out.println("see you soon!");

        int res = addnumbers(25,25);
        System.out.println("addition is = " + res);
        int res1 = addnumbers();
        System.out.println("addition is = " + res1);

        for(int i = 1 ; i <= 5 ; i++){

            int result = getsquare(i);
            System.out.println("square of " + i + " is = " + result);

        }
    }

    public static void Greetingcustomers(){

        System.out.println("hello to you!");
        System.out.println("hope your day goes well!");

    }
    public static int addnumbers(int val1 , int val2){
        int sum = val1 + val2;
        return sum;
    }

    public static int addnumbers(){
        int a = 4;
        int b = 5;

        int sum = a + b;
        return sum;
    }
    public static int getsquare(int x){
        return x * x;
    }
}

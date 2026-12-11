package IntroTopic;

public class Constr {
    String algo;

    Constr() {

        System.out.println("constructor is called");
        algo = "hello from obj";
    }

    Constr(String lang) {
        algo = lang;
        System.out.println(algo + "is the programming language");
    }

    public static void main(String[] args) {

        Constr obj = new Constr();
        System.out.println("this called " + obj.algo);

        Constr obj1 = new Constr("C++");

    }
}


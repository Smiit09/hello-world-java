package IntroTopic;

public class Lamp {

    boolean isOn;

    void turnOn(){
        isOn = true;
        System.out.println("light is on");

    }

    void turnOff(){
        isOn = false;
        System.out.println("lgiht is off");
    }

    public static void main(String[] args) {

        Lamp OnOff = new Lamp();

        Lamp led = new Lamp();

        led.turnOff();
        led.turnOn();

        OnOff.turnOn();
        OnOff.turnOff();

    }

}

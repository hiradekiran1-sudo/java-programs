package package_com.prac._dec09;

public class Bird {
    String sound;

    public Bird(String sound) {
        this.sound = sound;
    }

    public static void printBirdSound(String sound) {
        System.out.println("Bird Sound: " + sound);
    }

    public void showSound() {
        System.out.println("Sound: " + sound);
    }
}


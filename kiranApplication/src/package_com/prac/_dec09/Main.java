package package_com.prac._dec09;
public class Main {
    public static void main(String[] args) {

        // Static Method Reference
        Sound s1 = Bird::printBirdSound;
        s1.printSound("Chirp");

        // Instance Method Reference
        Voice v = new Voice();
        Sound s2 = v::myVoice;
        s2.printSound("Hello");

        // Constructor Reference
        BirdFactroy f1 = Sparrow::new;
        Bird sparrow = f1.create("Chirp");
        sparrow.showSound();

        BirdFactroy f2 = Parrot::new;
        Bird parrot = f2.create("Squawk");
        parrot.showSound();
    }
}

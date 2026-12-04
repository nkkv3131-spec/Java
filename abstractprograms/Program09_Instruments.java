abstract class Instrument {
    abstract void play();
    abstract void tune();
}

class Glockenspiel extends Instrument {
    @Override
    void play() {
        System.out.println("Glockenspiel is played by striking its metal bars with mallets.");
    }

    @Override
    void tune() {
        System.out.println("Glockenspiel bars are tuned to specific musical pitches.");
    }
}

class Violin extends Instrument {
    @Override
    void play() {
        System.out.println("Violin is played by drawing a bow across its strings.");
    }

    @Override
    void tune() {
        System.out.println("Violin is tuned by adjusting the pegs or fine tuners.");
    }
}

public class Program09_Instruments {
    public static void main(String[] args) {
        Instrument glockenspiel = new Glockenspiel();
        Instrument violin = new Violin();

        glockenspiel.play();
        glockenspiel.tune();

        System.out.println();

        violin.play();
        violin.tune();
    }
}

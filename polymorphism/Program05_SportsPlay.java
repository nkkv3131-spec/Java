class Sports {
    void play() {
        System.out.println("Playing a sport.");
    }
}

class Football extends Sports {
    @Override
    void play() {
        System.out.println("Playing football: kick the ball and score goals.");
    }
}

class Basketball extends Sports {
    @Override
    void play() {
        System.out.println("Playing basketball: dribble and shoot the ball.");
    }
}

class Rugby extends Sports {
    @Override
    void play() {
        System.out.println("Playing rugby: run with the ball and try to score.");
    }
}

public class Program05_SportsPlay {
    public static void main(String[] args) {
        Sports[] sports = {new Football(), new Basketball(), new Rugby()};

        for (Sports sport : sports) {
            sport.play();
        }
    }
}
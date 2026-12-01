import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class MusicLibrary {
    private List<String> songs = new ArrayList<String>();
    private Random random = new Random();

    public void addSong(String song) { songs.add(song); }
    public boolean removeSong(String song) { return songs.remove(song); }
    public void playRandomSong() {
        if (songs.isEmpty()) {
            System.out.println("The music library is empty.");
        } else {
            String song = songs.get(random.nextInt(songs.size()));
            System.out.println("Playing: " + song);
        }
    }
}

public class Exercise15 {
    public static void main(String[] args) {
        MusicLibrary library = new MusicLibrary();
        library.addSong("Perfect");
        library.addSong("Believer");
        library.addSong("Shape of You");
        library.removeSong("Believer");
        library.playRandomSong();
    }
}

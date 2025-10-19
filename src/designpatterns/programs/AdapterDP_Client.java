package designpatterns.programs;

//Adapter (bridge between interfaces)
public class AdapterDP_Client {
    static void main(String[] args) {
        LegacyPlayer legacy = new LegacyPlayer();

        // Using Adapter to make it compatible
        MediaPlayer player = new MediaAdapter(legacy);
        player.play("song.Maahive from Highway movie");  // Playing WAV file: song.wav
    }
}
//Target Interface (what the client expects)
interface MediaPlayer {
    void play(String filename);
}
//Adaptee (existing incompatible class)
class LegacyPlayer {
    void playWavFile(String filename) {
        System.out.println("Playing WAV file: " + filename);
    }
}
// 👉 Problem: MediaPlayer expects a play(String) method,but LegacyPlayer only has playWavFile(String).
class MediaAdapter implements MediaPlayer {
    private LegacyPlayer legacyPlayer;

    public MediaAdapter(LegacyPlayer legacyPlayer) {
        this.legacyPlayer = legacyPlayer;
    }

    @Override
    public void play(String filename) {
        legacyPlayer.playWavFile(filename); // adapts method
    }
}

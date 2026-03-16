package utilitaries;

public class Playlist {
    public Music first;
    public Music last;

    public void addMusic(int id, String name, String artist) {
        Music newMusic = new Music(id, name, artist);


        if (first == null) {
            first = newMusic;
            last = newMusic;
        } else { 
            newMusic.previous = last;
            last.next = newMusic;
            last = newMusic;


        }
    }
}

package utilitaries;

public class Playlist {
    public Music first;
    public Music last;
    public Music current;
    
    public void addMusic(int id, String name, String artist) {
        Music newMusic = new Music(id, name, artist);


        if (first == null) {
            first = newMusic;
            last = newMusic;
            current = first;
        } else { 
            newMusic.previous = last;
            last.next = newMusic;
            last = newMusic;
        }
    }


    public void next() {
         if (current.next != null) {
             current = current.next;
       } else {
            System.out.println("End of playlist");
        }
    }

    public void previous(){
        if (current.previous != null) {
            current = current.previous;

        } else {
            System.out.println("Start of playlist");
        }
    }

    public void showPlaylist() {
        Music aux = first;

        while (aux != null) {
            System.out.println(aux);
            aux = aux.next;
        }
    }
    
    public void showReverse() {
        Music aux = last;

        while (aux != null) {
            System.out.println(aux);
            aux = aux.previous;
        }
    }

public void removePlayed() {
    if (first == null) {
        return;
    } 
    
    first = first.next;
    
    if (first != null) {
        first.previous = null;
    } else {
        last = null;
    }
    
    current = first; 
}
}

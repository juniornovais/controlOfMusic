package utilitaries;

public class Music {
    //int id, String nome, String artista
    private int id;
    private String name;
    private String artist;
    public Music next;
    public Music previous;

    

    public Music(int id, String name, String artist) {
        this.id = id;
        this.name = name;
        this.artist = artist;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getArtist() {
        return artist;
    }
    public void setArtist(String artist) {
        this.artist = artist;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Música: " + name + " | Artista: " + artist;

    }
  


}

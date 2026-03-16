import utilitaries.Playlist;

public class Main {
    public static void main(String[] args) {
        Playlist minhaLista = new Playlist();

        minhaLista.addMusic(1, "Imagine", "John Lennon");
        minhaLista.addMusic(2, "Billie Jean", "Michael Jackson");
        minhaLista.addMusic(3, "Halo", "Beyoncé");
        minhaLista.addMusic(4, "Numb", "Linkin Park");
        minhaLista.addMusic(5, "Viva La Vida", "Coldplay");

        System.out.println("PLAYLIST EM ORDEM NORMAL");
        minhaLista.showPlaylist();
        System.out.println();

        System.out.println("PLAYLIST EM ORDEM REVERSA ");
        minhaLista.showReverse();
        System.out.println();

        System.out.println("SIMULANDO O PLAYER ");
        System.out.println("Iniciando em: " + minhaLista.current);
        
        System.out.println("Avançando duas músicas...");
        minhaLista.next();
        minhaLista.next();
        System.out.println("Tocando agora: " + minhaLista.current);

        System.out.println("Voltando uma música...");
        minhaLista.previous();
        System.out.println("Tocando agora: " + minhaLista.current);
        System.out.println();

        System.out.println("REMOVENDO A PRIMEIRA MÚSICA");
        minhaLista.removePlayed();
        
        System.out.println("PLAYLIST ATUALIZADA");
        minhaLista.showPlaylist();
        
        if (minhaLista.current != null) {
            System.out.println("Player resetado para o novo início: " + minhaLista.current);
        }
    }
}
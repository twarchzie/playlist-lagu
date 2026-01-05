public class Playlist {

    Song head;

    public Playlist() {
        head = null;
    }

    public void addSong(String title) {
        Song newSong = new Song(title);

        if (head == null) {
            head = newSong;
        } else {
            Song current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newSong;
        }
    }

    public void displayPlaylist() {
        if (head == null) {
            System.out.println("Playlist kosong yaa!");
            return;
        }

        Song current = head;
        int nomor = 1;

        while (current != null) {
            System.out.println(nomor + ". " + current.title);
            current = current.next;
            nomor++;
        }
    }

    public static void main(String[] args) {
        Playlist playlist = new Playlist();

        playlist.addSong("Remaja - HIVI!");
        playlist.addSong("Tampar - Juicy Luicy");
        playlist.addSong("Asing - Juicy Luicy");
        playlist.addSong("Nanti Kita Seperti Ini - Batas Senja");
        playlist.addSong("Kita Usahakan Rumah Itu - Sal Priadi");
        playlist.addSong("Waking Up Together With You - Ardhito Pramono");
        playlist.addSong("Blue Jeans - GANGGA");
        playlist.addSong("La La Lost You - NIKI, 88rising");
        playlist.addSong("Who Knows - Daniel Caesar");
        playlist.addSong("Best Part (feat. H.E.R) - Daniel Caesar, H.E.R");
        playlist.addSong("Hold Me Down - Daniel Caesar");
        playlist.addSong("Get You (feat. Kali Uchis) - Daniel Caesar, Kali Uchis");
        playlist.addSong("Loose - Daniel Caesar");
        playlist.addSong("Ivy - Frank Ocean");
        playlist.addSong("White Ferrari - Frank Ocean");
        playlist.addSong("Godspeed - Frank Ocean");
        playlist.addSong("Pink Matter - Frank Ocean");
        playlist.addSong("Pink + White - Frank Ocean");
        playlist.addSong("Moon River - Frank Ocean");
        playlist.addSong("ARE WE STILL FRIENDS? - Tyler, The Creator");
        playlist.addSong("Iris - The Goo Goo Dolls");
        playlist.addSong("December - Neck Deep");
        playlist.addSong("Last Night On Earth - Green Day");
        playlist.addSong("Disenchanted - My Chemical Romance");
        playlist.addSong("I Don't Love You - My Chemical Romance");
        playlist.addSong("A Little Piece of Heaven - Avenged Sevenfold");
        playlist.addSong("The Man Who Can't Be Moved - The Script");
        playlist.addSong("You'll Find Lovers Like You and Me - Reality Club");
        playlist.addSong("I Wish I Was Your Joke - Reality Club");
        playlist.addSong("Is It The Answer - Reality Club");
        playlist.addSong("Am I Bothering You? - Reality Club");
        playlist.addSong("2112 - Reality Club");
        playlist.addSong("A Sorrowful Reunion - Reality Club");
        playlist.addSong("Losing Us. - Raissa Anggiani");

        System.out.println("Playlist Lagu:");
        playlist.displayPlaylist();
    }
}

public class Main {
    public static void main(String[] args) {
        Artist rocky = new Artist("A$AP Rocky", "hip-hop", 2011);
        Artist trofim = new Artist("TROFIM GRANN", "pop", 0);
        System.out.println(rocky);
        System.out.println(trofim);

        Song trunks = new Song("Trunks", rocky, 224);
        Song dreaming = new Song("Am I Dreaming", rocky, 256);
        Song shared = new Song("Кроме нас", trofim, 165);
        Song guessed = new Song("Я тебя разгадал", trofim, 184);
        Song alan = new Song("Alan", null, 0);

        Artist badArtist = new Artist(" ", null, 1899);
        Song badSong = new Song(null, null, -5);
        System.out.println("Invalid artist: " + badArtist);
        System.out.println("Invalid song: " + badSong);

        Playlist winter = new Playlist("зима", 5);
        Playlist summer = new Playlist("лето", 5);
        winter.add(guessed);
        winter.add(shared);
        winter.add(alan);
        summer.add(shared);
        summer.add(trunks);
        summer.add(dreaming);
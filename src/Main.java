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

        winter.playAll();
        summer.playAll();
        winter.playAll();
        shared.like();
        shared.like();
        trunks.like();

        System.out.println();
        winter.printReport();
        summer.printReport();
        System.out.println("Same object: " + (winter.get(1) == summer.get(0)));
        System.out.println("зима - Кроме нас: " + winter.get(1).getPlays());
        System.out.println("лето - Кроме нас: " + summer.get(0).getPlays());

        System.out.println();
        System.out.println("Moved up: " + winter.moveUp(1));
        System.out.println("Most played: " + winter.mostPlayed());
        System.out.println("Removed from зима: " + winter.remove(0));
        winter.printReport();
        System.out.println("Still in лето: " + summer.get(0));

        Song[] copy = summer.getSongs();
        copy[0] = null;
        System.out.println("Copy: " + copy[0]);
        System.out.println("Original: " + summer.get(0));
    }
}

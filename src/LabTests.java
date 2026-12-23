public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(boolean condition, String message) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + message);
        } else {
            failed++;
            System.out.println("FAIL: " + message);
        }
    }

    public static void main(String[] args) {
        System.out.println("Normal cases");
        Artist artist = new Artist("A$AP Rocky", "hip-hop", 2011);
        Song a = new Song("Trunks", artist, 224);
        Song b = new Song("Am I Dreaming", artist, 256);
        Song c = new Song("Am I Dreaming", artist, 256);
        Playlist list = new Playlist("лето", 4);

        check(artist.isActiveIn(2011) && !artist.isActiveIn(2010)
                && artist.toString().equals("A$AP Rocky (hip-hop, since 2011)"), "Debut year");
        check(a.getArtist() == artist && a.duration().equals("3:44"), "Artist and duration");
        a.play();
        a.play();
        check(a.like() && a.likeRate() == 0.5, "One like in two plays");
        check(list.add(a) && list.add(b) && list.add(c), "Distinct songs with equal titles");
        check(list.totalSeconds() == 736, "Total duration");
        check(list.moveUp(1) && list.get(0) == b && list.get(1) == a, "Swap neighbors");
        check(list.remove(1) == a && list.get(1) == c && list.getCount() == 2, "Remove and shift");

        Song[] copy = list.getSongs();
        check(copy.length == 2 && copy[0] == b && copy[1] == c, "Copy keeps song objects");
        copy[0] = null;
        check(list.get(0) == b, "Changing the copy leaves the playlist intact");

        Playlist second = new Playlist("зима", 1);
        second.add(c);
        list.playAll();
        check(b.getPlays() == 1 && c.getPlays() == 1 && list.mostPlayed() == b, "First wins a tie");
        second.playAll();
        check(list.get(1).getPlays() == 2 && list.mostPlayed() == c, "Shared plays and leader");

        System.out.println("Boundary cases");
        check(new Artist("A", "pop", 1900).getDebutYear() == 1900
                && new Artist("B", "pop", 2026).getDebutYear() == 2026, "Year limits");
        check(new Song("Min", artist, 1).duration().equals("0:01")
                && new Song("Max", artist, 3600).duration().equals("60:00"), "Length limits");
        Playlist empty = new Playlist("Empty", 0);
        check(empty.getCapacity() == 1 && new Playlist("Big", 101).getCapacity() == 100,
                "Capacity limits");
        check(empty.mostPlayed() == null && empty.getSongs().length == 0
                && empty.totalSeconds() == 0, "Empty playlist");
        check(!second.add(a) && second.getCount() == 1, "Full playlist");
        check(b.like() && !b.like() && b.getLikes() == 1, "One like per play");

        System.out.println("Invalid cases");
        Artist bad = new Artist(null, " ", 1899);
        check(bad.toString().equals("Unknown artist (other)") && !bad.isActiveIn(2026)
                && new Artist("A", "pop", 2027).getDebutYear() == 0, "Unknown artist and year");
        Song invalid = new Song(" ", null, 3601);
        check(invalid.getTitle().equals("Untitled") && invalid.getArtist().getName().equals("Unknown artist")
                && invalid.getSeconds() == 0 && invalid.duration().equals("-:--"), "Unknown song data");
        check(!invalid.like() && invalid.likeRate() == 0.0, "No likes before playing");
        check(new Playlist(null, 5).getName().equals("New playlist"), "Missing playlist name");
        check(!list.add(null) && !list.add(b) && list.getCount() == 2, "Null and duplicate songs");
        check(list.get(-1) == null && list.remove(2) == null && !list.moveUp(0)
                && !list.moveUp(2) && list.get(0) == b && list.get(1) == c, "Invalid indexes");

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}

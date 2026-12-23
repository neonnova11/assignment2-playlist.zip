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

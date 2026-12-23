public class LabTests {
    private static int passed = 0, failed = 0;
    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        }
        else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }
    public static void main(String[] args) {
        Artist weeknd = new Artist("The Weeknd", "r&b", 2010);
        Artist drake = new Artist("Drake", "hip-hop", 2006);
        Song a = new Song("Blinding Lights", weeknd, 185);
        check("duration 185 is 3:05", a.duration().equals("3:05"));
        a.play();
        check("like after play works", a.like() && a.getLikes() == 1);
        Playlist p = new Playlist("Rakhymzhan's Playlist 1", 5);
        p.add(a);
        Song b = new Song("God's Plan", drake, 199);
        p.add(b);
        check("add puts songs in order", p.getCount() == 2 && p.get(1) == b);
        check("isActiveIn after debut", weeknd.isActiveIn(2020));
        check("year 2026 is kept, 1900 is kept",
                new Artist("X", "pop", 2026).getDebutYear() == 2026
                        && new Artist("X", "pop", 1900).getDebutYear() == 1900);
        check("isActiveIn the debut year itself", weeknd.isActiveIn(2010) && !weeknd.isActiveIn(2009));
        Song c = new Song("Starboy", weeknd, 230);
        c.play();
        c.like();
        check("second like for one play is refused", !c.like() && c.getLikes() == 1);
        check("capacity 0 becomes 1, 500 becomes 100",
                new Playlist("Q", 0).getCapacity() == 1 && new Playlist("Q", 500).getCapacity() == 100);
        Playlist one = new Playlist("One", 1);
        one.add(a);
        check("full playlist refuses add", !one.add(b) && one.getCount() == 1);
        Artist bad = new Artist("", null, 1500);
        check("invalid artist gets unknown values",
                bad.getName().equals("Unknown artist") && bad.getGenre().equals("other")
                        && bad.getDebutYear() == 0 && !bad.isActiveIn(2020));
        Song badSong = new Song(null, null, 9999);
        check("invalid song gets unknown values",
                badSong.getTitle().equals("Untitled") && badSong.getArtist().getName().equals("Unknown artist")
                        && badSong.duration().equals("-:--"));
        check("like without play is refused, likeRate is 0.0",
                !badSong.like() && badSong.likeRate() == 0.0);
        Playlist d = new Playlist("D", 5);
        d.add(a);
        check("same song twice and null are refused", !d.add(a) && !d.add(null) && d.getCount() == 1);
        check("bad index: get, remove, moveUp",
                d.get(5) == null && d.remove(-1) == null && !d.moveUp(0));
        Playlist r = new Playlist("R", 5);
        Song x = new Song("Hotline Bling", drake, 267), y = new Song("Save Your Tears", weeknd, 215), z = new Song("Rakhymzhan", drake, 150);
        r.add(x);
        r.add(y);
        r.add(z);
        check("remove leaves no gap", r.remove(0) == x && r.getCount() == 2 && r.get(0) == y && r.get(2) == null);
        Song[] copy = r.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", copy.length == 2 && r.get(0) == y);
        System.out.println();
        System.out.println(passed + " passed, " + failed + " failed");
    }
}

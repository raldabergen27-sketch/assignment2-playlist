public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays;
    private int likes;
    public Song(String title, Artist artist, int seconds) {
        if (title == null || title.isBlank()) {
            this.title = "Untitled";
        }
        else this.title = title;
        if (artist == null) {
            this.artist = new Artist(null, null, 0);
        }
        else this.artist = artist;
        if (seconds >= 1 && seconds <= 3600) {
            this.seconds = seconds;
        }
        else this.seconds = 0;
        this.plays = 0;
        this.likes = 0;
    }
    public String getTitle() {return title;}
    public Artist getArtist() {return artist;}
    public int getSeconds() {return seconds;}
    public void play() {
        plays++;
    }
    public boolean like() {
        if (this.likes == this.plays) {
            return false;
        }
        else {
            this.likes++;
            return true;
        }
    }
    public int getLikes() {return likes;}
    public int getPlays() {return plays;}
    public double likeRate() {
        if (this.plays == 0) {
            return 0.0;
        }
        return (double) this.likes / this.plays;
    }
    public String duration() {
        if (this.seconds == 0) {
            return "-:--";
        }
        int min = this.seconds / 60;
        int sec = this.seconds % 60;
        return String.format("%d:%02d", min, sec);
    }
    @Override
    public String toString() {
        return title + ", " + artist.getName() + ", " + duration() + " | PLAYS " + plays + " | LIKES " + likes;
    }
}

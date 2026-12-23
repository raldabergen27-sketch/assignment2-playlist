public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count;
    public Playlist(String name, int capacity) {
        if (name == null || name.isBlank()) {
            this.name = "New playlist";
        }
        else this.name = name;
        int size = capacity;
        if (size < 1) {
            size = 1;
        }
        else if (size > 100) {
            size = 100;
        }
        this.songs = new Song[size];
        this.count = 0;
    }
    public String getName() {return name;}
    public int getCount() {return count;}
    public int getCapacity() {return songs.length;}
    public boolean add(Song s){
        if (songs.length - count == 0) {
            return false;
        }
        if (s == null) {
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (songs[i] == s) {
                return false;
            }
        }
        songs[count] = s;
        count++;
        return true;
    }
    public Song get(int index) {
        if (index >= 0 && index < count) {
            return songs[index];
        }
        return null;
    }
    public Song remove(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        Song removed = songs[index];
        for (int i = index; i < count - 1; i++) {
            songs[i] = songs[i + 1];
        }
        songs[count - 1] = null;
        count--;
        return removed;
    }
    public boolean moveUp(int index) {
        if (index < 1 || index >= count) {
            return false;
        }
        Song tmp = songs[index];
        songs[index] = songs[index - 1];
        songs[index - 1] = tmp;
        return true;
    }
    public void playAll() {
        for (int i = 0; i < count; i++) {
            songs[i].play();
        }
    }
    public int totalSeconds() {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            sum += songs[i].getSeconds();
        }
        return sum;
    }
    public Song mostPlayed() {
        Song best = null;
        for (int i = 0; i < count; i++) {
            Song s = songs[i];
            if (best == null || s.getPlays() > best.getPlays()) {
                best = s;
            }
        }
        return best;
    }
    public Song[] getSongs() {
        Song[] copy = new Song[count];
        for (int i = 0; i < count; i++) {
            copy[i] = songs[i];
        }
        return copy;
    }
    @Override
    public String toString() {
        int total = totalSeconds();
        return name + " | " + count + "/" + songs.length + " songs | total "
                + String.format("%d:%02d", total / 60, total % 60);
    }
    public void printReport() {
        System.out.println(toString());
        for (int i = 0; i < count; i++) {
            System.out.println("  " + (i + 1) + ". " + songs[i]);
        }
    }
}

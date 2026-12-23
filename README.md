# Assignment 2: Playlist

## 1. What the program does
The program is the core of a music app. An Artist never changes after it is created. A Song belongs to one artist and counts how many times it was played and liked; one like is allowed per play. A Playlist keeps songs in a fixed order in an array, and the same song object can be in several playlists at once. Bad input is stored as an unknown value and never crashes the program.

![classes](docs/classes.png)

## 2. How to compile and run
```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Main output:

![main](docs/screenshots/main.png)

![main2](docs/screenshots/main2.png)

Tests (16 passed, 0 failed):

![labtests](docs/screenshots/labtests.png)

## 3. Questions

**Why may getArtist() return the object itself, while getSongs() must return a new array?**
Artist is safe: even if someone gets access to it, they cannot change anything in it, so it is safe to return it. But the songs array can be changed: anyone could write songs[0] = null. That is why getSongs() returns a copy: the copy can be changed as much as you like, and the playlist will not be affected.

**Why is the link between Playlist and Song an aggregation?**
A song exists on its own, separately from the playlist; the playlist only keeps a reference to it, and the same song can be in two different playlists, like God's Plan. Even if the song is removed from the playlist or the playlist is deleted, the song does not disappear. This is what makes it different from composition, where a part lives only while the whole object lives.

**One bug I met and how I fixed it:**
Honestly, there were not many bugs, only sometimes in syntax. The idea of the assignment is easy, and I mostly mixed up the difference between this.field and the plain parameter.

## 4. AI use
tool:Claude
I only used AI in the 'main.java' and in 'LabTests.java' because there were a lot of details that needed to be taken into account when producing the outputs. So I decided to use AI to avoid possible mistakes in the output. Overall, I wrote all the rest of the code myself, and I also came up with the ideas and approaches to solve each task on my own.

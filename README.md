# Assignment 2 — Playlist

## 1. What the program does

This program keeps songs in playlists and calculates the total of the song lengths that are known. A song can have only one artist, which is why Am I Dreaming is credited to A$AP Rocky. For the sample song Alan, neither the artist nor the length is known. Кроме нас belongs to both зима and лето, so its plays and likes are identical in the two playlists.

![UML class diagram](docs/classes.png)

## 2. How to compile and run

You need JDK 17 or later. Run these commands from a terminal in the project folder:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

If your JDK reads source files with a different encoding by default, make sure they are saved as UTF-8 and compile them with `javac -encoding UTF-8 -d out src/*.java`.

### Main output

![Main output](docs/screenshots/Main.png)

### Test results

![All 23 checks passed](docs/screenshots/LabTests.png)

## 3. Design and a bug

**Why is it safe for getArtist() to return the same object?** Artist has no setters and all of its fields are final, so whoever receives the object cannot change it. Arrays do not work this way. If getSongs() handed out the original array, the caller could set its first element to null. That would leave a gap in the playlist while the song count stayed unchanged. Returning a new array keeps the order safe, and the songs themselves are still shared between playlists.

**Why is this aggregation?** Songs exist independently of playlists and can be created before them. For instance, Кроме нас is a single song used by both зима and лето. After Main removes it from зима, it is still in лето, with all of its plays and likes.

**What went wrong?** With Java set to Arabic language settings, two time tests failed. String.format printed the locale's own digits, so the output did not match expected text such as 3:44. I fixed the format by passing java.util.Locale.ROOT in Song.duration() and Playlist.toString(). After that, all 23 checks passed under both settings.

## 4. AI use
I wrote the code and completed the assignment myself. I used AI tools strictly as a helper to review my code's logic, look for potential bugs and edge cases (such as locale formatting issues), and improve the wording of my commit messages and documentation. All final code, fixes, and test results were verified by me locally.
 

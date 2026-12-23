# Assignment 2 — Playlist

**Student:** Sanzhar Musilimov  
**Course:** Object-Oriented Programming (Java)

## 1. About the project

This is a simple music playlist program in Java. It has three main classes: Artist, Song and Playlist. A song has an artist, a duration, play count and like count. A playlist stores songs in an array and lets me add, remove, move and play them. The same song object can be used in different playlists.

### Class diagram

![UML class diagram](docs/classes.png)

## 2. How to run

Requirements: Java 17 or newer. Open a terminal in the project folder.

Compile:

```bash
javac -d out src/*.java
```

Run the main program:

```bash
java -cp out Main
```

Run the tests:

```bash
java -cp out LabTests
```

### Main output

![Main output](docs/screenshots/main-output.png)

### Test results

The 10 checks cover normal cases, boundary values, invalid input and array copying. In my run, all 10 tests passed and 0 failed.

![Test output](docs/screenshots/tests-output.png)

## 3. Encapsulation and relationships

**Why can getArtist() return the object, but getSongs() must return a new array?**

Artist has final fields and no setters, so its data cannot be changed after creation. It is safe to return the Artist object itself. An array can be changed from outside the class, so getSongs() returns a new array with the same song references. Changing a cell in the copy does not change the original playlist.

**Why is Playlist and Song an aggregation?**

A song can exist without a playlist. It can also be added to more than one playlist. When I play the same song through two playlists, both show the same play count because they reference the same object.

**One bug I met**

I accidentally put methods inside the constructor and forgot some closing braces. Java gave me compilation errors. I fixed the braces so that each method is inside the class but outside the constructor. After that I compiled the project again.

## 4. AI use

I used ChatGPT to understand Java concepts, work through the Artist, Song, Playlist, Main and LabTests classes, get code examples, troubleshoot compilation errors and prepare comments. ChatGPT also helped draft this README and prepare the UML diagram. I typed and ran the project on my computer and checked the output. AI code completion in the IDE was turned off.

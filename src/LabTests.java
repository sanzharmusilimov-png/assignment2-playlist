public class LabTests {

    // Количество пройденных и проваленных тестов
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        // Создание объектов
        Artist artist = new Artist("The Weeknd", "pop", 2010);
        Song song = new Song("Starboy", artist, 185);
        Playlist playlist = new Playlist("Favorites", 5);

        // Проверка имени артиста
        check("Artist name", artist.getName().equals("The Weeknd"));

        // Проверка времени песни
        check("Song duration", song.duration().equals("3:05"));

        // Добавление песни
        check("Add song", playlist.add(song));

        // Проверка минимального года
        Artist boundaryArtist = new Artist("Test", "pop", 1900);
        check("Minimum debut year", boundaryArtist.getDebutYear() == 1900);

        // Проверка максимального времени песни
        Song boundarySong = new Song("Test", artist, 3600);
        check("Maximum duration", boundarySong.getSeconds() == 3600);

        // Проверка минимального размера плейлиста
        Playlist boundaryPlaylist = new Playlist("Test", 1);
        check("Minimum capacity", boundaryPlaylist.getCapacity() == 1);

        // Проверка пустого имени
        Artist invalidArtist = new Artist(null, "", 1800);
        check("Invalid artist", invalidArtist.getName().equals("Unknown artist"));

        // Проверка неправильного времени песни
        Song invalidSong = new Song("Test", artist, -100);
        check("Invalid duration", invalidSong.getSeconds() == 0);

        // Добавление пустой песни
        check("Reject null song", playlist.add(null) == false);

        // Проверка копии массива
        Song[] copy = playlist.getSongs();
        copy[0] = null;
        check("Array copy", playlist.get(0) == song);

        // Вывод результатов
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }

    // Проверка тестов
    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }
}

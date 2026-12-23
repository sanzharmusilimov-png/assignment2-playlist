public class Song {

    // Название песни
    private final String title;

    // Объект исполнителя
    private final Artist artist;

    // Длительность песни в секундах
    private final int seconds;

    // Количество прослушиваний
    private int plays;

    // Количество лайков
    private int likes;

    // Конструктор для создания песни
    public Song(String title, Artist artist, int seconds) {

        // Проверяем название песни
        if (title == null || title.isBlank()) {
            this.title = "Untitled";
        } else {
            this.title = title;
        }

        // Проверяем наличие исполнителя
        if (artist == null) {
            this.artist = new Artist(null, null, 0);
        } else {
            this.artist = artist;
        }

        // Проверяем допустимую длительность песни
        if (seconds >= 1 && seconds <= 3600) {
            this.seconds = seconds;
        } else {
            this.seconds = 0;
        }

        // Начальное количество лайков и прослушиваний
        this.likes = 0;
        this.plays = 0;
    }

    // Возвращаем название песни
    public String getTitle() {
        return title;
    }

    // Возвращаем объект исполнителя
    public Artist getArtist() {
        return artist;
    }

    // Возвращаем длительность песни
    public int getSeconds() {
        return seconds;
    }

    // Возвращаем количество лайков
    public int getLikes() {
        return likes;
    }

    // Возвращаем количество прослушиваний
    public int getPlays() {
        return plays;
    }

    // Увеличиваем количество прослушиваний
    public void play() {
        plays++;
    }

    // Добавляем лайк, если это возможно
    public boolean like() {
        if (plays > likes) {
            likes++;
            return true;
        } else {
            return false;
        }
    }

    // Вычисляем отношение лайков к прослушиваниям
    public double likeRate() {
        if (plays == 0) {
            return 0.0;
        }

        return (double) likes / plays;
    }

    // Переводим секунды в минуты и секунды
    public String duration() {
        if (seconds == 0) {
            return "-:--";
        }

        int minutes = seconds / 60;
        int remaining = seconds % 60;

        return String.format("%d:%02d", minutes, remaining);
    }

    // Возвращаем полную информацию о песне
    public String toString() {
        return title + " - " + artist.getName() +
                " (" + duration() + ")" +
                ", Plays: " + plays +
                ", Likes: " + likes;
    }
}
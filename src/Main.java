public class Main {
    public static void main(String[] args) {
        // Создаем имполителей
        Artist weeknd = new Artist("The Weeknd", "pop", 2010);
        Artist neighbourhood = new Artist("The neighbourhood", "rock", 2011);
        Artist arctic_monkeys = new Artist("Arctic Monkeys", "rocl", 2006);
        Artist chase_atlantic = new Artist("Chase Atlantic", "pop rock", 2014);
        Artist TV_Girls = new Artist("TV Girls", "indie pop", 2010);
        // Создаём песни
        Song song1 = new Song("Blinding Lights", weeknd, 200);
        Song song2 = new Song("Starboy", weeknd, 230);
        Song song3 = new Song("Sweater Weather", neighbourhood, 240);
        Song song4 = new Song("Do I Wanna Know?", arctic_monkeys, 270);
        Song song5 = new Song("Swim", chase_atlantic, 230);
        Song song6 = new Song("Lowers Rock", TV_Girls, 210);
        Song song7 = new Song("Sanzhar", weeknd, 210);
        // Создаём два плейлиста
        Playlist playlist1 = new Playlist("Favorites", 10);
        Playlist playlist2 = new Playlist("Nyights Music", 10);
        // Добавляем песни в первый плейлист
        playlist1.add(song1);
        playlist1.add(song2);
        playlist1.add(song3);
        playlist1.add(song7);
        // Добавляем песни во второй плейлист
        playlist2.add(song1);
        playlist2.add(song4);
        playlist2.add(song5);
        playlist2.add(song6);
        // Прослушиваем плейлисты
        playlist1.playAll();
        playlist1.playAll();
        playlist2.playAll();
        // Ставим лайки песням
        song1.like();
        song1.like();
        song2.like();
        song4.like();
        // Выводим информацию о плейлистах
        playlist1.printReport();
        playlist2.printReport();
        // Проверяем количество прослушиваний общей песни
        System.out.println("Playlist 1: " + playlist1.get(0).getPlays());
        System.out.println("Playlist 2: " + playlist2.get(0).getPlays());
        // Перемещаем вторую песню на первую позицию
        playlist1.moveUp(1);
        // Удаляем песню с индексом 2
        System.out.println("Removed: " + playlist1.remove(2));
        // Выводим самую прослушиваемую песню
        System.out.println("Most played: " + playlist1.mostPlayed());
        // Выводим обновлённый плейлист
        playlist1.printReport();
        // Проверяем обработку неправильных данных
        Artist invalidArtist = new Artist(null, "", 1800);
        Song invalidSong = new Song("", null, -100);

        System.out.println(invalidArtist);
        System.out.println(invalidSong);
        // Получаем копию массива песен
        Song[] copy = playlist1.getSongs();
        // Изменяем копию
        copy[0] = null;
        // Проверяем, что оригинальный плейлист не изменился
        System.out.println("Copy: " + copy[0]);
        System.out.println("Original: " + playlist1.get(0));
    }

}
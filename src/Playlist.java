public class Playlist {
    // Название плейлиста
    private final String name;
    // Массиы песен
    private final Song[] songs;
    // Количесто добавленных песен
    private int count;

    // Конструктор для создания плейлиста
    public Playlist(String name, int capacity) { // capacity - максимальное количество песен
        if (name == null || name.isBlank()) {
            this.name = "New playlist";
        } else {
            this.name = name;
        }

        // Ограничение от 1 до 100
        if (capacity < 1) {
            capacity = 1;
        } else if (capacity > 100) {
            capacity = 100;
        }
        // Создаем массив для хранения песен
        this.songs = new Song[capacity];
        // Изночально плейлист пустой
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return songs.length;
    }

    // добовляем песнб в плейлист
    public boolean add(Song s) {
        if (s == null || count == songs.length) {
            return false;
        }
        // проверяем наличие дубликатов
        for (int i = 0; i < count; i++) {
            if (songs[i] == s) {
                return false;
            }
        }
        // добовляем новую песню
        songs[count] = s;
        count++;
        return true;
    }

    // Возвращаем песню по указанному индексу
    public Song get(int index) {
        // Проверяем, не выходит ли индекс за пределы добавленных песен
        if (index < 0 || index >= count) {
            return null;
        }
        // Возвращаем песню из массива
        return songs[index];
    }

    // Удаляем песню по индексу
    public Song remove(int index) {
        // Проверяем правильность индекса
        if (index < 0 || index >= count) {
            return null;
        }
        // Запоминаем удаляемую песню
        Song removed = songs[index];
        // Сдвигаем оставшиеся песни влево
        for (int i = index; i < count - 1; i++) {
            songs[i] = songs[i + 1];
        }
        // Уменьшаем количество песен
        count--;
        // Очищаем освободившуюся ячейку
        songs[count] = null;
        // возвращяем удаленную песню
        return removed;
    }

    // Перемещаем песню на одну позицию вверх
    public boolean moveUp(int index) {
        // Проверяем, можно ли переместить песню
        if (index <= 0 || index >= count) {
            return false;
        }
        // Временно сохраняем песню
        Song temp = songs[index];
        // Меняем две соседние песни местами
        songs[index] = songs[index - 1];
        songs[index - 1] = temp;

        return true;
    }

    // Считаем общую длительность плейлиста
    public void playAll() {
        for (int i = 0; i < count; i++) {
            songs[i].play();
        }
    }

    // Считаем общую длительность плейлиста
    public int totalSeconds() {
        int total = 0;
        // Проходим по всем песням
        for (int i = 0; i < count; i++) {
            total += songs[i].getSeconds();
        }
        // Возвращаем общую длительность
        return total;
    }

    // Находим самую прослушиваемую песню
    public Song mostPlayed() {
        // Если плейлист пустой
        if (count == 0) {
            return null;
        }
        // Предполагаем, что первая песня самая популярная
        Song best = songs[0];
        // Ищем песню с большим количеством прослушиваний
        for (int i = 1; i < count; i++) {
            if (songs[i].getPlays() > best.getPlays()) {
                best = songs[i];
            }
        }
        return best;
    }

    // Возвращаем копию массива песен
    public Song[] getSongs() {
        // Создаём новый массив размером count
        Song[] copy = new Song[count];
        // Копируем ссылки на песни
        for (int i = 0; i < count; i++) {
            copy[i] = songs[i];
        }
        // Возвращаем новый массив
        return copy;
    }

    // Возвращаем информацию о плейлисте
    public String toString() {
        // Получаем общую длительность
        int total = totalSeconds();
        // Переводим секунды в минуты и секунды
        int minutes = total / 60;
        int remaining = total % 60;
        // Формируем строку с информацией
        return name + " (" + count + "/" + songs.length +
                "), Total time: " +
                String.format("%d:%02d", minutes, remaining);
    }

    // Выводим полный отчёт о плейлисте
    public void printReport() {
        // Выводим название и общую информацию
        System.out.println(toString());
        // Выводим каждую песню с её номером
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + songs[i]);
        }
    }
}
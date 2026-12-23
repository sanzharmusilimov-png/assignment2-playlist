public class Artist {
    // Данные исполнителя
    // private — запрещает прямой доступ из других классов
    // final — запрещает изменение после инициализации
    private final String name;
    private final String genre;
    private final int debutYear;

    // Конструктор для создания испонителя
    public Artist(String name, String genre, int debutYear) {
        // Проверям есть ли имя или он неизвестен
        if (name == null || name.isBlank()) {
            this.name = "Unknown artist";
        } else {
            this.name = name;
        }
        // Проверям есть ли жанр или являетя другим
        if (genre == null || genre.isBlank()) {
            this.genre = "other";
        } else {
            this.genre = genre;
        }
        // Проверям входит ли дебют в диапозон
        if (debutYear >= 1900 && debutYear <= 2026) {
            this.debutYear = debutYear;
        } else {
            this.debutYear = 0;
        }
    }

    // Возвращает имя исполнителя
    public String getName() {
        return name;
    }

    // Возвращяет жанр исполнителя
    public String getGenre() {
        return genre;
    }

    // Возвращяет год дебюта
    public int getDebutYear() {
        return debutYear;
    }

    // Проверяем, дебютировал ли исполнитель к указанному году
    // Если год дебюта неизвестен, возвращаем false
    public boolean isActiveIn(int year) {
        return year >= debutYear && debutYear != 0;
    }

    // Формируем текст с информацией об исполнителе
    public String toString() {
        // Если год неизвестен, возвращаем только имя и жанр
        if (debutYear == 0) {
            return name + "(" + genre + ")";
        } else {
            // Если год известен, добавляем его к тексту
            return name + "(" + genre + ", since" + debutYear + ")"; // возвращяем имя жанр и год
        }
    }
}

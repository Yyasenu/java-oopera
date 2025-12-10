public class MusicalShow extends Show {
    private String musicAuthor;
    private String librettoText;

    public MusicalShow(String title, int duration, Director director,
                       String musicAuthor, String librettoText) {
        super(title, duration, director);
        this.musicAuthor = musicAuthor;
        this.librettoText = librettoText;
    }
    public String getMusicAuthor() { return musicAuthor; }
    public String getLibrettoText() { return librettoText; }

    public void printLibretto() {
        System.out.println("Текст либретто:");
        System.out.println(librettoText);
    }
}
class Ballet extends MusicalShow {
    private String choreographer;

    public Ballet(String title, int duration, Director director,
                  String musicAuthor, String librettoText, String choreographer) {
        super(title, duration, director, musicAuthor, librettoText);
        this.choreographer = choreographer;
    }
    public String getChoreographer() { return choreographer; }

    @Override
    public String toString() {
        return "Балет: \"" + getTitle() + "\"\n" +
                "Длительность: " + getDuration() + " минут\n" +
                "Режиссёр: " + getDirector().getName() + " " + getDirector().getSurname() + "\n" +
                "Автор музыки: " + getMusicAuthor() + "\n" +
                "Хореограф: " + choreographer + "\n" +
                "Количество актёров: " + getListOfActors().size();
    }
}
class Opera extends MusicalShow {
    private int choirSize;

    public Opera(String title, int duration, Director director,
                 String musicAuthor, String librettoText, int choirSize) {
        super(title, duration, director, musicAuthor, librettoText);
        this.choirSize = choirSize;
    }
    public int getChoirSize() { return choirSize; }

    @Override
    public String toString() {
        return "Опера: \"" + getTitle() + "\"\n" +
                "Длительность: " + getDuration() + " минут\n" +
                "Режиссёр: " + getDirector().getName() + " " + getDirector().getSurname() + "\n" +
                "Автор музыки: " + getMusicAuthor() + "\n" +
                "Размер хора: " + choirSize + " человек\n" +
                "Количество актёров: " + getListOfActors().size();
    }
}

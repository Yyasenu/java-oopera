public class Theatre {
    public static void main(String[] args) {
        Actor actor1 = new Actor("Петр", "Пашков", "мужской ", 181);
        Actor actor2 = new Actor("Василий", "Манков", "мужской ", 175);
        Actor actor3 = new Actor("Мария", "Каблукова", "женский ", 160);

        Director director1 = new Director("Алина", "Сысоева", "женский ", 10);
        Director director2 = new Director("Кирилл", "Васько", "мужской ", 12);

        String musicAuthor = "Петр Чайковский";
        String choreographer = "Алиса Малаева";

        // Исправляем типы переменных
        Show classicShow = new Show("Колобок ", 120, director1);
        Ballet balletShow = new Ballet("Лебединое озеро ", 151, director2, musicAuthor,
                "Классическая история ", choreographer);
        Opera operaShow = new Opera("Евгений Онегин ", 180, director1, musicAuthor,
                "По мотивам Пушкина ", 40);


        classicShow.addActor(actor2);
        classicShow.addActor(actor3);


        balletShow.addActor(actor1);

        operaShow.addActor(actor2);
        operaShow.addActor(actor1);

        System.out.println("Список актеров спектаклей");
        classicShow.printActors();  // Исправлено имя метода
        System.out.println();
        balletShow.printActors();
        System.out.println();
        operaShow.printActors();
        System.out.println();

        System.out.println("Замена актера в спектакле <Колобок>");
        classicShow.replaceActor(actor2, actor1);
        System.out.println();
        classicShow.printActors();
        System.out.println();

        // Исправляем создание несуществующего актера
        operaShow.replaceActor(new Actor("Неизвестный", "Актёр", "мужской", 170), actor1);
        System.out.println();


        System.out.println("Либретто балетного спектакля");
        balletShow.printLibretto();
        System.out.println();

        System.out.println("Либретто оперного спектакля");
        operaShow.printLibretto();
        System.out.println();
    }
}

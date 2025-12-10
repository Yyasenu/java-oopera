import java.util.ArrayList;

public class Show {
    private String title;
    private int duration;
    private Director director;
    protected ArrayList<Actor> listOfActors = new ArrayList<>();

    public Show (String title, int duration, Director director) {
        this.title = title;
        this.duration = duration;
        this.director = director;
    }
    public String getTitle() { return title; }
    public int getDuration() { return duration; }
    public Director getDirector() { return director; }
    public ArrayList<Actor> getListOfActors() { return listOfActors; }

    public void printActors() {
        System.out.println("Актеры спектакля " + title + ":");
        if (listOfActors.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            for (Actor actor : listOfActors) {
                System.out.println(" - " + actor);
            }
        }
    }
    public void addActor(Actor actor) {
        if (actor == null) {
            System.out.println("Ошибка! Актер не может быть null");
            return;
        }
        if (listOfActors.contains(actor)) {
            System.out.println("Актер уже добавлен в список");
        } else {
            listOfActors.add(actor);
            System.out.println("Актер " + actor + " добавлен");
        }
    }
    public void replaceActor(Actor oldActor, Actor newActor) {
        if (oldActor == null) {
            System.out.println("Актер не может быть null");
            return;
        }
        int index = listOfActors.indexOf(oldActor);
        if (index == -1) {
            System.out.println("Актер " + oldActor + " не найден в списке");
        } else {
            listOfActors.set(index, newActor);
            System.out.println("Актер " + oldActor + " заменен на " + newActor);
        }
    }
}

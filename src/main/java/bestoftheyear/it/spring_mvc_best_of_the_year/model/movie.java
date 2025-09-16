package bestoftheyear.it.spring_mvc_best_of_the_year.model;

public class movie {

    private int id;

    private String title;

    public movie(int id, String title){
        this.id=id;
        this.title=title;

    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

}

package demo.spring.jdbc;

public class Movie {
    private int id;
    private String name;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Movie(int id, String name) {
        super();
        this.id = id;
        this.name = name;
    }

    public Movie() {
        super();
    }
}

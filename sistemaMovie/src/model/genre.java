package model;

public class genre {
	private int id_genre;
    private String name;

    public genre() {
    }

    public genre(int id_genre, String name) {
        this.id_genre = id_genre;
        this.name = name;
    }

    public int getId_genre() {
        return id_genre;
    }

    public void setId_genre(int id_genre) {
        this.id_genre = id_genre;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}

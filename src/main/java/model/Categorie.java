package model;

public class Categorie {
    private int id;
    private String lebelle;

    public Categorie(int id, String lebelle) {
        this.id = id;
        this.lebelle = lebelle;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLebelle() {
        return lebelle;
    }

    public void setLebelle(String lebelle) {
        this.lebelle = lebelle;
    }

    @Override
    public String toString() {
        return "Categorie{" +
                "id=" + id +
                ", lebelle='" + lebelle + '\'' +
                '}';
    }
}

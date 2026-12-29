package emsi.biblio.model;

public class Livre {
    private int id;
    private String titre;
    private String auteur;
    private int annee;
    private boolean disponible;

    /** Nouveau livre : l'id sera donné par la base. */
    public Livre(String titre, String auteur, int annee) {
        this(0, titre, auteur, annee, true);
    }

    /** Livre lu depuis la base. */
    public Livre(int id, String titre, String auteur, int annee, boolean disponible) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
        this.disponible = disponible;
    }

    public int getId()            { return id; }
    public String getTitre()      { return titre; }
    public String getAuteur()     { return auteur; }
    public int getAnnee()         { return annee; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}

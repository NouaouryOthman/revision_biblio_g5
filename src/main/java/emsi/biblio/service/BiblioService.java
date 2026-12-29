package emsi.biblio.service;

import emsi.biblio.model.Livre;

import java.util.ArrayList;
import java.util.List;

public class BiblioService {
    // ETAPE 3 : déclarer le DAO
    // private final Dao<Livre> dao = new LivreDao();

    public List<Livre> lister() {
        return new ArrayList<>();          // ETAPE 3
    }

    public void ajouter(String titre, String auteur, int annee) {
        // ETAPE 3
    }

    public void supprimer(Livre livre) {
        // ETAPE 3
    }

    public void emprunterRendre(Livre livre) {
        // ETAPE 3 : inverser disponible, puis enregistrer
    }

    public List<Livre> rechercher(List<Livre> livres, String texte) {
        return livres;                     // ETAPE 3 : stream, filter, sorted
    }

    public long nombreDisponibles(List<Livre> livres) {
        return 0;                          // ETAPE 3 : Outils.compter
    }
}

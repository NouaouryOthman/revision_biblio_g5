package emsi.biblio.ui;

import emsi.biblio.model.Livre;
import emsi.biblio.service.BiblioService;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class LivresController {
    @FXML private TextField champTitre, champAuteur, champAnnee, champRecherche;
    @FXML private TableView<Livre> table;
    @FXML private TableColumn<Livre, Integer> colId, colAnnee;
    @FXML private TableColumn<Livre, String> colTitre, colAuteur, colDispo;
    @FXML private Button boutonExporter;
    @FXML private Label message;

    private final BiblioService service = new BiblioService();
    private final ObservableList<Livre> livres = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // Exemple pour la première colonne
        colId.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getId()));
        // ETAPE 4 : les 4 autres colonnes, table.setItems(livres), recharger()
    }

    private void recharger() {
        // ETAPE 4
    }

    @FXML
    private void ajouter() {
        // ETAPE 4 : lire les champs, vérifier, service.ajouter, recharger
    }

    @FXML
    private void supprimer() {
        // ETAPE 4
    }

    @FXML
    private void emprunterRendre() {
        // ETAPE 4
    }

    @FXML
    private void rechercher() {
        // ETAPE 4
    }

    @FXML
    private void exporter() {
        // ETAPE 5 : appeler ExportService
        // ETAPE 6 : faire l'export dans un thread
    }

    private void alerte(String texte) {
        new Alert(Alert.AlertType.WARNING, texte).show();
    }
}

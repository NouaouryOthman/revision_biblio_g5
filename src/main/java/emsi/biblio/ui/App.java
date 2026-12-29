package emsi.biblio.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("livres.fxml"));
        Scene scene = new Scene(loader.load(), 860, 520);
        scene.getStylesheets().add(getClass().getResource("emsi.css").toExternalForm());
        stage.setTitle("EMSI - Bibliothèque");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

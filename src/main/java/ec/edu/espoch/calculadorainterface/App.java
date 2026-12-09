package ec.edu.espoch.calculadorainterface;

import java.io.IOException;
import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("interfacesCalculadora"), 640, 560);

        URL cssUrl = App.class.getResource("/styles/interfacescalculadora.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }

        stage.setScene(scene);
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        String nombreArchivo = fxml.endsWith(".fxml") ? fxml : fxml + ".fxml";
        URL location = App.class.getResource(nombreArchivo);
        if (location == null) {
            location = App.class.getResource("/ec/edu/espoch/calculadorainterface/" + nombreArchivo);
        }
        if (location == null) {
            throw new IllegalStateException("No se encontró el archivo FXML: " + nombreArchivo);
        }
        FXMLLoader fxmlLoader = new FXMLLoader(location);
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}
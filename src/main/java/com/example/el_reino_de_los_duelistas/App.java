package com.example.el_reino_de_los_duelistas;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                App.class.getResource("/com/example/el_reino_de_los_duelistas/view/main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 980, 660);

        URL css = App.class.getResource("/com/example/el_reino_de_los_duelistas/view/styles.css");
        if (css != null) {
            scene.getStylesheets().add(css.toExternalForm());
        }

        stage.setTitle("El Reino de los Duelistas");
        stage.setScene(scene);
        stage.show();
    }
}

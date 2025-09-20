package org.sunburn.simulacioncostco;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import org.sunburn.simulacioncostco.GUI.CajaGUI;

import java.io.IOException;

public class Starter extends Application {



    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Starter.class.getResource("SimSelector.fxml"));
        AnchorPane root = (AnchorPane) fxmlLoader.load();
        Scene scene = new Scene(root);

        stage.setTitle("Simulator");
        stage.setScene(scene);
        stage.show();
    }
}

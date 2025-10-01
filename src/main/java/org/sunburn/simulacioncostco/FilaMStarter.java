package org.sunburn.simulacioncostco;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import org.sunburn.simulacioncostco.Logica.Simulacion;

import java.io.IOException;

public class FilaMStarter extends Application {


    private long t;
    private long tick;
    public FilaMStarter(long simulacionTime, long tickSpeed) {
        super();
        t = simulacionTime;
        tick = tickSpeed;
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Starter.class.getResource("SimUnique.fxml"));
        AnchorPane root = (AnchorPane) fxmlLoader.load();
        Scene scene = new Scene(root);
        stage.setTitle("Simulator");

        Simulacion sim = new Simulacion(false, root,t,tick);

        stage.setScene(scene);
        stage.setFullScreen(true);
        stage.show();
    }

}

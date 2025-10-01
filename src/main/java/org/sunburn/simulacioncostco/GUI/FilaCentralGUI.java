package org.sunburn.simulacioncostco.GUI;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;
import org.sunburn.simulacioncostco.Logica.Entidad;
import org.sunburn.simulacioncostco.Logica.FilaCentral;

import java.util.ArrayList;

public class FilaCentralGUI {

    // mostrar cuantas entidades hay en la fila central, nunca ha servido de nada, lol
    private ArrayList<ImageView> entidades = new ArrayList<ImageView>();
    private Image entidad = new Image(getClass().getResource("/Entidad.png").toExternalForm());
    private FilaCentral yo;
    private int x;
    private int y;

    public FilaCentralGUI(FilaCentral fila,int x, int y){
        yo = fila;
        this.x = x;
        this.y = y;
    }

    public void drawEntities(AnchorPane root) {
        for (int i = 0; i < entidades.size(); i++) {
            ImageView ente = new ImageView(entidad);
            ente.setX(x+100);
            ente.setY(y+(i*32));
            ente.setScaleX(0.1);
            ente.setScaleY(0.1);

            entidades.add(ente);
        }

        for(ImageView ente: entidades){
            root.getChildren().add(ente);
        }
    }

    public void removeEntities(AnchorPane root) {
        for(ImageView ente: entidades){
            root.getChildren().remove(ente);
        }
    }






}

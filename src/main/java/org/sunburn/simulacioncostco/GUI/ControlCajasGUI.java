package org.sunburn.simulacioncostco.GUI;

import java.util.ArrayList;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import org.sunburn.simulacioncostco.Logica.Caja;
import org.sunburn.simulacioncostco.Logica.ConjuntoCajas;

public class ControlCajasGUI {

    ArrayList<CajaGUI> cajas = new ArrayList<>();
    ConjuntoCajas conjunto;
    ArrayList<ImageView> entidades = new ArrayList<>();
    int x;
    int y;

    public ControlCajasGUI(ConjuntoCajas controlCajas, int x, int y) {
        conjunto = controlCajas;
        this.x = x;
        this.y = y;

    }

    public void drawCajas(AnchorPane root)
    {
        for(int i = 0; i<conjunto.getCajas().size();i++)
        {
            Caja c = conjunto.getCajas().get(i);

            cajas.add(new CajaGUI(x+(i*120),y,c));

            root.getChildren().add(cajas.get(i).getCajaImage());

            for(int j = 0; j<c.getSize(); j++) {
                ImageView e = new ImageView(new Image(getClass().getResource("/Entidad.png").toExternalForm()));
                e.setX(x+(i*120));
                e.setY(y+(j*32)+240);
                e.setScaleX(0.1);
                e.setScaleY(0.1);

                entidades.add(e);

                root.getChildren().add(e);
            }
        }
    }

    public void removeCajas(AnchorPane root)
    {
        if(cajas.size()>0) {
            for (CajaGUI c : cajas) {
                root.getChildren().remove(c.getCajaImage());
            }
        }

        if(entidades.size()>0) {
            for (ImageView i : entidades) {
                root.getChildren().remove(i);
            }
        }
    }

}

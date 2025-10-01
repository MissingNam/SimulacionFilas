package org.sunburn.simulacioncostco.GUI;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import org.sunburn.simulacioncostco.Logica.Caja;
import org.sunburn.simulacioncostco.Logica.ConjuntoCajas;

import java.util.ArrayList;

public class ControlCajasGUIMulti extends ControlCajasGUI{


    ArrayList<CajaGUI> cajas = new ArrayList<>();
    ConjuntoCajas conjunto;
    ArrayList<ImageView> entidades = new ArrayList<>();
    AnchorPane pane;
    int x;
    int y;

    // se ne olvido impelementarlo, ya que Control Cajas GUI normal sirvio para lo mismo
    public ControlCajasGUIMulti(ConjuntoCajas controlCajas, int x, int y, AnchorPane root) {
        super(controlCajas,x,y,root);
        conjunto = controlCajas;
        this.x = x;
        this.y = y;
        pane = root;

        // crear las cajas
        for(int i = 0; i<12;i++)
        {
            Caja c = conjunto.getCajas().get(i);

            cajas.add(new CajaGUI(x+(i*120),y,c));

            pane.getChildren().add(cajas.get(i).getCajaImage());

        }



    }

    @Override
    // ponerle el marcador de entidades a cada caja
    public void drawCajas()
    {
        for(int i = 0; i<cajas.size();i++) {

            Caja caja = cajas.get(i).getCaja();

            for (int j = 0; j < caja.getSize(); j++) {
                ImageView e = new ImageView(new Image(getClass().getResource("/Entidad.png").toExternalForm()));
                e.setX(x + (i * 120));
                e.setY(y + (j * 32) + 240);
                e.setScaleX(0.1);
                e.setScaleY(0.1);
                e.setVisible(false);

                entidades.add(e);

                pane.getChildren().add(e);
            }
        }


    }

    @Override
    public void removeCajas()
    {
        for(ImageView e:entidades)
        {
            pane.getChildren().remove(e);
        }
    }



}

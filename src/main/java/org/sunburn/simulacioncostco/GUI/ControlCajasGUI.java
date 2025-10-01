package org.sunburn.simulacioncostco.GUI;

import java.util.ArrayList;

import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Font;
import org.sunburn.simulacioncostco.Logica.Caja;
import org.sunburn.simulacioncostco.Logica.ConjuntoCajas;
import org.sunburn.simulacioncostco.Logica.Entidad;
import org.sunburn.simulacioncostco.Logica.Fila;

public class ControlCajasGUI {

    ArrayList<CajaGUI> cajas = new ArrayList<>();
    ConjuntoCajas conjunto;
    ArrayList<Label> entidades = new ArrayList<>();
    ArrayList<Label> labels = new ArrayList<>();
    int x;
    int y;


    // dibujar las 12 cajas y sus entidades corresponientes
    public ControlCajasGUI(ConjuntoCajas controlCajas, int x, int y, AnchorPane root) {
        conjunto = controlCajas;
        this.x = x;
        this.y = y;

        for(int i = 0; i<12;i++)
        {
            Caja c = conjunto.getCajas().get(i);

            cajas.add(new CajaGUI(x+(i*120),y,c));


            root.getChildren().add(cajas.get(i).getCajaImage());

            Label lab = new Label("Atendidos: "+ c.getAtendidos());
            lab.setLayoutX(x+(i*120)+250);
            lab.setLayoutY(y+140);
            labels.add(lab);

            root.getChildren().add(lab);

            // las entidades siempre existen
            for(int j = 0; j<4; j++) {
                ImageView e = new ImageView(new Image(getClass().getResource("/Entidad.png").toExternalForm()));


                Label f = new Label("",e);
                f.setLayoutX((x-25)+(i*120));
                f.setLayoutY(y+(j*32)+240);
                f.setScaleX(0.1);
                f.setScaleY(0.1);
                f.setFont(new Font(100));
                f.setVisible(false);



                entidades.add(f);

                root.getChildren().add(f);

            }
        }

    }

    // dibuja las 12 cajas y actualiza su sprite si estan
    // abiertas o cerradas
    public void drawCajas()
    {
        for (int j = 0; j < cajas.size(); j++) {
            CajaGUI c = cajas.get(j);
            c.getCajaImage();

            labels.get(j).setText("Atendidos: "+ c.getCaja().getAtendidos());


            int baseIndex = j * 4;              // Índice base para las entidades de esta caja
            int cantidad = c.getCaja().getSize();    // Cantidad de entidades activas en esta caja

            for (int i = 0; i < 4; i++) {
                int index = baseIndex + i;
                if (i < cantidad) {
                    // ponerle el texto actual
                    Entidad[] e = c.getCaja().getEntidades().asArray();
                    if(e[i] != null) {
                        entidades.get(index).setText("" + e[i].getClientNumber());
                    }

                    entidades.get(index).setVisible(true);   // Mostrar entidad activa
                } else {
                    entidades.get(index).setVisible(false);  // Ocultar si no hay entidad
                }
            }
        }

    }

    // hace invisible las entidades.
    public void removeCajas()
    {
        for(int i = 0; i<entidades.size();i++)
        {
            entidades.get(i).setVisible(false);
        }
    }

}

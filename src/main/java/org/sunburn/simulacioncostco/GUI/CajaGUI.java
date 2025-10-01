package org.sunburn.simulacioncostco.GUI;

import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.sunburn.simulacioncostco.Logica.Caja;

public class CajaGUI {

    private Image cajaCerrada = new Image(getClass().getResource("/CajaCerrada.png").toExternalForm());
    private Image cajaAbrierta = new Image(getClass().getResource("/CajaAbierta.png").toExternalForm());
    private ImageView view = new ImageView(cajaCerrada);
    private Label l = new Label("Atendidos: 0");
    private Caja caja;

    // la cajaGUI solo revisa si esta cerrada o abierta
    // y cambia su imagen si esta en un estado y otro
    public CajaGUI(int x, int y, Caja caja)
    {
        view.setScaleX(0.1);
        view.setScaleY(0.1);
        view.setX(x);
        view.setY(y);
        l.setLayoutX(x);
        l.setLayoutY(y);
        this.caja = caja;
    }


    // actualiza la imagen actual y regresa el ImageView actualizado
    public ImageView getCajaImage()
    {
        if(caja.getSize() == 0)
        {
            caja.Close();
        }

        if(caja.isOpen())
        {
            view.setImage(cajaAbrierta);
        } else {
            view.setImage(cajaCerrada);
        }
        return view;
    }

    public Caja getCaja()
    {
        return caja;
    }

    public Label getMyLabel()
    {
        l.setText("Atendidos " +caja.getAtendidos());
        return l;
    }

}

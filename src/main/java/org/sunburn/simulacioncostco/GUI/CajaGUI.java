package org.sunburn.simulacioncostco.GUI;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.sunburn.simulacioncostco.Logica.Caja;

public class CajaGUI {

    Image cajaCerrada = new Image(getClass().getResource("/CajaCerrada.png").toExternalForm());
    Image cajaAbrierta = new Image(getClass().getResource("/CajaAbierta.png").toExternalForm());

    ImageView view = new ImageView(cajaCerrada);
    Caja caja;


    public CajaGUI(int x, int y, Caja caja)
    {
        view.setScaleX(0.1);
        view.setScaleY(0.1);
        view.setX(x);
        view.setY(y);
        this.caja = caja;
    }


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

}

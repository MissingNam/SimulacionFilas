package org.sunburn.simulacioncostco.GUI;

import javafx.scene.layout.AnchorPane;
import org.sunburn.simulacioncostco.Logica.Simulacion;

public class GUIControl {

    ControlCajasGUI ccGUI;
    FilaCentralGUI fcGUI;
    AnchorPane root;

    public GUIControl(AnchorPane root,  Simulacion sim)
    {
        ccGUI = new ControlCajasGUI(sim.getConjuntoCajas(),-200,-100);
        fcGUI =  new FilaCentralGUI(sim.getFilaCentral(), 100,50);
        this.root = root;
    }

    public void showAll()
    {
        ccGUI.drawCajas(root);
        fcGUI.drawEntities(root);
    }

    public void removeAll()
    {
        ccGUI.removeCajas(root);
        fcGUI.removeEntities(root);
    }



}

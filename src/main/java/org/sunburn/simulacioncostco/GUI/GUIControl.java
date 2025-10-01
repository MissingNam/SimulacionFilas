package org.sunburn.simulacioncostco.GUI;

import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import org.sunburn.simulacioncostco.Logica.Simulacion;

public class GUIControl {

    ControlCajasGUI ccGUI;
    FilaCentralGUI fcGUI;
    AnchorPane root;
    Label tiempo;
    Label clientes;
    Simulacion simulacion;

    // en resumen, esta se encarga de actualizar los GUIs, o almenso desirles que se actualizen
    public GUIControl(AnchorPane root,  Simulacion sim)
    {
        simulacion = sim;
        this.root = root;

        ccGUI = new ControlCajasGUI(sim.getConjuntoCajas(), -200, -100, root);

        fcGUI =  new FilaCentralGUI(sim.getFilaCentral(), 600,500);

        tiempo = new Label("Tiempo Restante: "+(sim.getSimulationTime()/1000)+" Segundos");
        clientes = new Label("Clientes Antendidos: "+sim.getClientesAtendidos());
        clientes.setLayoutX(500);
        clientes.setLayoutY(100);


        root.getChildren().add(tiempo);
        root.getChildren().add(clientes);
    }

    // actualizar lo mas reciente
    public void showAll()
    {
        ccGUI.drawCajas();
        fcGUI.drawEntities(root);
        tiempo.setText("Tiempo Restante: "+(simulacion.getSimulationTime()/1000)+" Segundos");
        clientes.setText("Clientes Antendidos: "+simulacion.getClientesAtendidos());
    }

    // solo utilizado para la simulacion multiple, ya que las 12
    // cajas siempre existen en la unica, meintras que en la
    //  multiple estan en un constante estado de detruccion
    // y creacion.
    public void removeAll()
    {
        ccGUI.removeCajas();
        fcGUI.removeEntities(root);
    }

    //Mostrar una ventana diciendo cuantos clientes fueron
    // atendidos durante el tiempo de simulacion.
    public void showSimEnd()
    {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Simulacion Terminada");
        alert.setHeaderText(null);
        alert.setContentText("La simulacion ha terminado; se han atendido "+
                simulacion.getClientesAtendidos()+" clientes.");
        alert.showAndWait();
    }



}

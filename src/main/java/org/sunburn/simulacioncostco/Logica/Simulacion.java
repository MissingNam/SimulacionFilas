package org.sunburn.simulacioncostco.Logica;


import javafx.application.Platform;
import javafx.scene.layout.AnchorPane;
import org.sunburn.simulacioncostco.GUI.GUIControl;

import java.util.ArrayList;

public class Simulacion{

    private ConjuntoCajas cajas;
    private FilaCentral filaCentral = new FilaCentral();
    private boolean simU = true;
    private final long TICK_MS = 500;
    private long simulationTime = 50000;
    private long attendedClients = 0;
    private GUIControl GC;

    public Simulacion(boolean SimType, AnchorPane root)
    {
        simU = SimType;
        cajas = new ConjuntoCajas(simU);
        GC = new GUIControl(root,this);

        // Crear el hilo de la simulación
        new Thread(() -> {
            while (simulationTime  > 0) {
                tick();
                try {
                    Thread.sleep(TICK_MS);
                } catch (InterruptedException e) {
                    break;
                }
            }
            printResults();
        }).start();
    }

    private void tick() {

        Platform.runLater(() -> {GC.removeAll();});

        // intentar expulsar entidad de caja
        for (int i = 0; i < 12; i++) {
            Caja caja = cajas.getCajas().get(i);
            if(caja.getSize() > 0) {
                Entidad e = caja.getTopEntidad();

                if (e != null) {
                    e.timePassed();

                    if (caja.tryExpulsate()) {
                        attendedClients++;
                    }
                }
            }
        }

        // intentar generar nueva entidad
        if (filaCentral.getEspera() <= 0) {
            filaCentral.createNewEntity();
        } else {
            filaCentral.timePassed();
        }

        // intentar que las entidades en fila entren a una caja
        if(filaCentral.Size() > 0) {
            Entidad e = filaCentral.peek();

            if (e != null) {
                if (e.tryToGetIntoBox(cajas.getCajas())) {
                    filaCentral.step();
                }
            }
        }

        simulationTime -= TICK_MS;

        Platform.runLater(() -> {GC.showAll();});
    }

    public void printResults()
    {
        System.out.println("Clientes Antendidos: "+attendedClients);
    }

    public FilaCentral getFilaCentral()
    {
        return filaCentral;
    }

    public ConjuntoCajas getConjuntoCajas()
    {
        return cajas;
    }

    public void setGUIController(GUIControl GuiControl)
    {
        GC = GuiControl;
    }


}

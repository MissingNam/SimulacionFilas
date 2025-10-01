package org.sunburn.simulacioncostco.Logica;


import javafx.application.Platform;
import javafx.scene.layout.AnchorPane;
import org.sunburn.simulacioncostco.GUI.GUIControl;

public class Simulacion{

    private ConjuntoCajas cajas;
    private FilaCentral filaCentral;
    private boolean simU = true;
    private long TICK_MS = 1000; // mil milisegundos = 1 segundo por tick , 1 tick = 0.5 min
    private double simulationTime = 60000; // 60 segundos = 30 min
    private long attendedClients = 0;
    private GUIControl GC;

    // llama a un thread para simular el tiempo
    public Simulacion(boolean SimType, AnchorPane root, double simTime, long tickSpeed)
    {
        TICK_MS = tickSpeed;
        simulationTime = simTime;

        simU = SimType;
        cajas = new ConjuntoCajas(simU);
        GC = new GUIControl(root,this);
        filaCentral = new FilaCentral(simU);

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

    // esto es lo que pasa cada tick, hay notas por aqui y por alla
    // pero en resumen la linea es la siguiente
    // expulsar de cajas -> generar nuevas entidades -> mover a caja la entidad -> actualizar GUI
    private void tick() {

        Platform.runLater(() -> {GC.removeAll();});

        // intentar expulsar entidad de las cajas

        for (int i = 0; i < 12; i++) {
            Caja caja = cajas.getCajas().get(i);
            if(caja.getSize() > 0) {
                    if (caja.tryExpulsate()) {
                        attendedClients++;
                    }
            }
        }


        // intentar generar nueva entidad si no, le avaza un tick (0.5 min)
        if (filaCentral.getEspera() <= 0) {
            filaCentral.createNewEntity();
        } else {
            filaCentral.timePassed();
        }

        Platform.runLater(() -> {GC.showAll();});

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

        System.out.println("Tiempo Restante: "+simulationTime);
    }

    // utilizado para debug, no tomar en cuenta
    public void printResults()
    {
        System.out.println("Clientes Antendidos: "+attendedClients);
        Platform.runLater(() -> {GC.showSimEnd(); });
    }

    // Los sistemas GUI son creados con referencias a estas cosas
    // asi puden estar al tanto de lo que pasa.
    public FilaCentral getFilaCentral(){return filaCentral;}

    public ConjuntoCajas getConjuntoCajas()
    {
        return cajas;
    }

    public void setGUIController(GUIControl GuiControl)
    {
        GC = GuiControl;
    }

    public double getSimulationTime(){return simulationTime;}

    public long getClientesAtendidos(){return attendedClients;}

    public boolean getSimulationType(){return simU;}


}

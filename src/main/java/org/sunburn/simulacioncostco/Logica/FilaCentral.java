package org.sunburn.simulacioncostco.Logica;

import java.util.ArrayList;
import java.util.Random;

public class FilaCentral extends Fila{

    private int espera = 0;
    private Random rand = new Random();
    boolean simType = true;
    private int clientsGenerated = 1;

    // cada tick (1) son 0.5 min, ya que 2 tick, son 1 min de simulacion.

    public FilaCentral(boolean sim){
        super();
        rand.setSeed(System.currentTimeMillis());
        simType = sim;
    }

    public void createNewEntity()
    {
        Entidad e = new Entidad(rand.nextInt(5)+6,simType,clientsGenerated); //
        put(e);

        clientsGenerated++;
        espera = rand.nextInt(2)+1; //
    }

    public void timePassed()
    {
        espera--;
    }

    public int getEspera()
    {
        return espera;
    }

    public int getSize()
    {
        return super.Size();
    }





}

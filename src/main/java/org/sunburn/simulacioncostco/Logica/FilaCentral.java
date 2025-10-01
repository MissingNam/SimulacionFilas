package org.sunburn.simulacioncostco.Logica;

import java.util.ArrayList;
import java.util.Random;

// hija de fila, genera las entidades y les dice que
// intenten meterse en una caja
public class FilaCentral extends Fila{

    private int espera = 0;
    private Random rand = new Random();
    boolean simType = true;
    private int clientsGenerated = 1;

    // cada tick (1) son 0.5 min, ya que 2 tick, son 1 min de simulacion.

    // inicia la semilla y el tipo de simulacion
    public FilaCentral(boolean sim){
        super();
        rand.setSeed(System.currentTimeMillis());
        simType = sim;
    }

    // crea una nueva entidad que se quedara de 6 a 10 ticks, (3 a 5 minutos)
    // tambien se pone un tiempo de 1 a 2 ticks (0.5 a 1 minutos) de espera
    // antes de generar una nueva
    public void createNewEntity()
    {
        Entidad e = new Entidad(rand.nextInt(5)+6,simType,clientsGenerated); //
        put(e);

        clientsGenerated++;
        espera = rand.nextInt(2)+1; //
    }

    // avanza el tiempo de espera y lo regresea.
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

package org.sunburn.simulacioncostco.Logica;

import java.util.ArrayList;
import java.util.Random;

public class FilaCentral extends Fila{

    private int espera = 0;
    private Random rand = new Random();

    // cada tick (1) son 0.5 min, ya que 2 tick, son 1 min de simulacion.

    public FilaCentral(){
        super();
        rand.setSeed(System.currentTimeMillis());
    }

    public void createNewEntity()
    {
        Entidad e = new Entidad(rand.nextInt(5)+6); //
        put(e);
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





}

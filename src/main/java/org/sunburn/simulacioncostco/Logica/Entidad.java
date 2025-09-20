package org.sunburn.simulacioncostco.Logica;

import java.util.ArrayList;

public class Entidad {

    private Entidad next = null;
    private int espera = 0;
    private boolean filaU = true;

    public Entidad(int espera)
    {
        this.espera = espera;
    }


    public void setNext(Entidad e)
    {
        next = e;
    }

    public Entidad getNext()
    {
        return next;
    }

    public int getEspera()
    {
        return espera;
    }

    // revisa en que tipo de simulacion estamos, si es de fila unica, revisa que caja tiene
    // disponibilidad, (o esta cerrada).
    public boolean tryToGetIntoBox(ArrayList<Caja> cajas)
    {

        if(filaU) {
            for (int i = 0; i<cajas.size();i++) {
                Caja caja = cajas.get(i);
                if (caja.addEntidad(this))
                {
                    return true;
                }
            }

        } else {

            Caja smallest = cajas.get(0);
            for(Caja caja : cajas)
            {
                if(caja.getSize() < smallest.getSize()) {
                    smallest = caja;
                }
            }
            if(smallest.addEntidad(this))
            {
                return true;
            }

        }
        return false;
    }

    public void timePassed()
    {
        espera-=1;
    }


}

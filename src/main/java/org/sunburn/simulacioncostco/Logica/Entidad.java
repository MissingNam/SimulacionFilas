package org.sunburn.simulacioncostco.Logica;

import java.util.ArrayList;

public class Entidad {

    private Entidad next = null;
    private int espera = 0;
    private boolean filaU = true;
    private int ClientNumber = 0;

    public Entidad(int espera, boolean simType, int clientNumber)
    {
        this.espera = espera;
        this.filaU = simType;
        this.ClientNumber = clientNumber;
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

            Caja smallest = cajas.getFirst();
            for(Caja caja : cajas)
            {
                if(caja.getSize() < smallest.getSize()) {
                    smallest = caja;
                }
            }
            return smallest.addEntidad(this);

        }
        return false;
    }

    public void timePassed()
    {
        espera-=1;
    }

    public int getClientNumber()
    {
        return ClientNumber;
    }


}

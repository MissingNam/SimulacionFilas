package org.sunburn.simulacioncostco.Logica;

import java.util.ArrayList;

public class Entidad {

    private Entidad next = null;
    private int espera = 0;
    private boolean filaU = true;
    private int ClientNumber = 0;

    // las entidades representan a las personitas en la simulacion
    public Entidad(int espera, boolean simType, int clientNumber)
    {
        this.espera = espera;
        this.filaU = simType;
        this.ClientNumber = clientNumber;
    }

    // ya que las filas en multiple en teoria pueden crecer al infinito,
    // lo hice por modulos.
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
    // disponibilidad, (o esta cerrada), si lo esta, entra, si no, prueba con la siguiente hasta la ultima
    // y deja de intentar, si es multiple, revisa las filas de izquierda a derecha y entra
    // en la que tiene menos personas al final de la revisison.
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

    // pasar el tiempo de simulacion
    public void timePassed()
    {
        espera-=1;
    }

    // para lo grafico
    public int getClientNumber()
    {
        return ClientNumber;
    }


}

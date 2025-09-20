package org.sunburn.simulacioncostco.Logica;

import java.util.ArrayList;

public class ConjuntoCajas {

    ArrayList<Caja> cajas = new ArrayList<>();
    private boolean simU = true;
    // crear todas las cajas
    public ConjuntoCajas(boolean SimType)
    {
        simU = SimType;
        for(int i = 0; i < 12; i++)
        {
            cajas.add(new Caja(simU));
        }
    }

    public ArrayList<Caja> getCajas()
    {
        return cajas;
    }



    public boolean allFull()
    {
        int llenas = 0;
        for(Caja caja: cajas)
        {
            if(caja.isFull())
            {
                llenas++;
            }
        }

        if(llenas == cajas.size())
        {
            return true;
        } else {
            return false;
        }

    }








}

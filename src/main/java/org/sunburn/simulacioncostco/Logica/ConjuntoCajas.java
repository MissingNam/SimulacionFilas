package org.sunburn.simulacioncostco.Logica;

import java.util.ArrayList;

public class ConjuntoCajas {

    ArrayList<Caja> cajas = new ArrayList<>();
    private boolean simU = true;
    // crear todas las cajas las 12 y las conserva
    public ConjuntoCajas(boolean SimType)
    {
        simU = SimType;
        for(int i = 0; i < 12; i++)
        {
            cajas.add(new Caja(simU));
        }
    }

    // el unico motivo por el que esta clase existe es no tener
    // que crear varios arrayList de cajas, o tener muchas
    // referencias en los metodos.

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

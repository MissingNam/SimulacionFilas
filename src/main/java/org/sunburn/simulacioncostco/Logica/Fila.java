package org.sunburn.simulacioncostco.Logica;

public class Fila {

    private Entidad inicio = null;
    private Entidad fin = null;
    private int size = 0;


    public Fila() {

    }

    public Fila(Entidad inicio) {
        this.inicio = inicio;
        this.fin = inicio;
    }

    public void put(Entidad entidad)
    {
        if(inicio == null)
        {
            inicio = entidad;
            fin = inicio;
        }
        entidad.setNext(fin);
        fin = entidad;
        size++;

    }

    public Entidad peek()
    {
        return inicio;
    }

    // avanzar un paso, se remueve la entidad primera y se determina la segunda como
    // primera, si la primera y ultima son iguales, se pone null.
    public Entidad step()
    {
        Entidad e = inicio;
        Entidad f = fin;
        size--;
        if(e == f) {
            fin = null;
            inicio = null;
            return e;
        }

        while(f.getNext() != e)
        {
            f = f.getNext();
        }

        f.setNext(null);
        inicio = f;
        return inicio;
    }

    public int Size()
    {
        return size;
    }

    public boolean isEmpty()
    {
        return size == 0;
    }




}

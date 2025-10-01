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
        entidad.setNext(null); // el nuevo elemento será el último, así que su next es null

        if (inicio == null) {
            inicio = entidad;
            fin = entidad;
        } else {
            fin.setNext(entidad); // el que era el último ahora apunta al nuevo
            fin = entidad;
        }

        size++;
    }

    public Entidad peek()
    {
        return inicio;
    }

    // avanzar un paso, se remueve la entidad primera y se determina la segunda como
    // primera, si la primera y ultima son iguales, se pone null.
    public Entidad step() {
        if (inicio == null) {
            return null; // para saber porque crashea si sucede
        }

        Entidad e = inicio;
        inicio = inicio.getNext();

        if (inicio == null) {
            // si no queda nada no hay nada
            fin = null;
        }

        size--;
        return e;
    }


    public int Size()
    {
        return size;
    }

    public boolean isEmpty()
    {
        return size == 0;
    }

    // perdonenme porfa plis, no pude hacerlo sin que se vaciara solo
    public Entidad[] asArray()
    {
        Entidad[] array = new Entidad[size];
        int index = 0;

        // vaciar la fila y guardar en array
        while(size > 0) {
            Entidad a = this.step();
            array[index] = a;
            index ++;
        }

        for(int i = 0; i < array.length; i++)
        {
            this.put(array[i]);
        }

        return array;
    }





}

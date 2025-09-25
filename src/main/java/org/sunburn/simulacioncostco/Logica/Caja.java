package org.sunburn.simulacioncostco.Logica;

public class Caja {

    private int max = 4; // maximo 4 entidades
    private Fila entidades; // fila de entidades
    private int size = 0; // entidades actuales
    private boolean open = false; // estado de la caja
    private boolean simU = true;
    private int atendidos = 0;

    public Caja(boolean simType) {
        simU = simType;

        entidades = new Fila();
        if (!simU) {
            max = 999999;
        }
    }

    // añadir una entidad si no estamos llenos
    public boolean addEntidad(Entidad e) {
        if (!open) {
            Open();
        }

        if (size < max) {
            entidades.put(e);
            size++;
            return true;
        } else {
            return false;
        }
    }

    public boolean tryExpulsate() {
        Entidad expul = entidades.peek();
        if (expul != null) {
            if (expul.getEspera() <= 0) {
                entidades.step();
                size--;

                if (size <= 0) {
                    Close();
                }

                atendidos++;
                return true;
            } else {
                expul.timePassed();
                return false;
            }
        }
        return false;
    }

    public void Open() {
        open = true;
    }

    public void Close() {
        open = false;
    }

    public int getSize() {
        return size;
    }

    public boolean isFull() {
        return size == max;
    }

    public Entidad getTopEntidad() {
        if (!entidades.isEmpty()) {
            return entidades.peek();
        } else {
            return null;
        }
    }

    public boolean isOpen() {
        return open;
    }

    public int getAtendidos() {
        return atendidos;
    }

    public Fila getEntidades()
    {
        return entidades;
    }

}

package com.unida.proyecto1_poo_avanzado;

/**
 *
 * @author laboratorioasu
 */
public abstract class Empleado implements Pagable {
    protected String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
    
    

    
    
}

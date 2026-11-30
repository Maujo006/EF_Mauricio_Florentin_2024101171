/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.unida.proyecto1_poo_avanzado;

/**
 *
 * @author laboratorioasu
 */
public class EmpleadoAsalariado extends Empleado{
    private double SalarioMensual;
    
    public EmpleadoAsalariado(String nombre, double SalarioMensual){
        super(nombre);
        this.SalarioMensual = SalarioMensual;
    }

    
    @Override
    public double calcularSueldo(){
        return SalarioMensual;
    }
    
}

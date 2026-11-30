/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.unida.proyecto1_poo_avanzado;

/**
 *
 * @author laboratorioasu
 */
public class Proyecto1_POO_Avanzado {

    public static void main(String[] args) {
        Pagable emp = new EmpleadoAsalariado("Mauricio Florentin", 8000000.00);
        System.out.println("Sueldo liquidado: Gs " + emp.calcularSueldo());
    }
}

package org.example.examen2bredes.model;

public class EmpleadoFijo extends Empleado {

    public EmpleadoFijo(String nombre, double salarioBase, int antiguedad) {
        super(nombre, salarioBase, antiguedad);
    }

    @Override
    public double calcularSalario() {
        double salario = getSalarioBase() + (getAntiguedad() * 100);
        return Math.max(salario, 7000);
    }
}
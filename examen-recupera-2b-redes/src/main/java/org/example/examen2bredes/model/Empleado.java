package org.example.examen2bredes.model;

public abstract class Empleado {

    private String nombre;
    private double salarioBase;
    private int antiguedad;

    public Empleado(String nombre, double salarioBase, int antiguedad) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
        this.antiguedad = antiguedad;
    }

    public abstract double calcularSalario();

    public double aplicarSalarioMinimo(double salarioBase){
        if (salarioBase < 7000) {
            return 7000;
        }
        return salarioBase;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public int getAntiguedad() {
        return antiguedad;
    }
}
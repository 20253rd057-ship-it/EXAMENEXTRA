public class EmpleadoPorHoras extends Empleado {

    private int horas;
    private double pagoHora;

    public EmpleadoPorHoras(String nombre, double salarioBase, int antiguedad, int horas, double pagoHora) {
        super(nombre, salarioBase, antiguedad);
        this.horas = horas;
        this.pagoHora = pagoHora;
    }

    @Override
    public double calcularSalario() {
        return horas * pagoHora;
    }
}
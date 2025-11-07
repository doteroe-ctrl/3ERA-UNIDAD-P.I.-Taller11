package Personas;

public abstract class Empleado {
    public abstract double calcularSalario();
    public double mostrarDetalles(){
        return calcularSalario();
    }
}

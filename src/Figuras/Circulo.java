package Figuras;

public class Circulo extends Figura{
    protected double radio;
    protected final double PI = 3.1416;

    public Circulo(double radio){
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        area = PI * radio * radio;
        return area;
    }
    
}

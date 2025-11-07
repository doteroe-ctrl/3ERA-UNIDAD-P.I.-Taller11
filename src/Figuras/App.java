package Figuras;
public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("********************************************");

        Rectangulo rec1 = new Rectangulo(5, 6);
        System.out.println("El area del rectangulo es: " + rec1.calcularArea());

        Circulo cir1 = new Circulo(5);
        System.out.println("El radio del circulo es: "+ cir1.calcularArea());
    }
}

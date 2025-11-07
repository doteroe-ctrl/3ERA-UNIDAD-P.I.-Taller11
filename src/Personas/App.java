package Personas;

public class App {
    public static void main(String[] args){
        Gerente g1 = new Gerente();
        System.out.println("el salario de gerente es: "+g1.mostrarDetalles());

        Vendedor v1 = new Vendedor();
        System.out.println(("El salario de vendedor es: "+v1.mostrarDetalles()));

        //ERRROR ErrorClaseAbstracta e1 = new ErrorClaseAbstracta();
    }

}

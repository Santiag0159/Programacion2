public class AppConcurrencia {
    public static void main(String[] args) throws InterruptedException {
        
        System.out.println("Seccion 1: Creacion de Hilos");
        Seccion1.ejecutar();

        System.out.println("Seccion 2: Condicion de Carrera");
        Seccion2.ejecutar();

        System.out.println("Seccion 3: Sinconizacion");
        Seccion3.ejecutar();

        System.out.println("Seccion 4: Ciclo de vida");
        Seccion4.ejecutar();

    }
}
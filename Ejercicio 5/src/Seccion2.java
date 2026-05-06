class Seccion2{
    static void ejecutar() throws InterruptedException{

        //Ejercicio 2.1: ambos hilos comparten tendecia
        Contador contador = new Contador();
        
        Thread t1 = new Thread(() -> {
            for (int i =0; i < 10000; i++) contador.incrementar();
        });
        Thread t2 = new Thread(() -> {
            for (int i=0; i<10000;i++) contador.incrementar();
        });
        t1.start(); 
        t2.start();
        t1.join();
        t2.join();

        //Esperado 20000 - real:
        System.out.println("Resultado sin Sync (Esperado 20000)" + contador.getValor());

    }
}
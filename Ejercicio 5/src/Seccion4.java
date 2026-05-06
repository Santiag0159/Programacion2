class Seccion4 {
    static void ejecutar() throws InterruptedException{
        //Ejercicio 4.1 
        Thread tBaja = new Thread(() -> {
            System.out.println("Identidad: " + Thread.currentThread().getName()
        + " | Prioridad: " + Thread.currentThread().getPriority());
        });

        Thread tAlta = new Thread(() -> {
            System.out.println("Identidad: " + Thread.currentThread().getName()
        + " | Prioridad: " + Thread.currentThread().getPriority());
        });

        tBaja.setName("Hilo-Baja");
        tAlta.setName("Hilo-Alta");
        tBaja.setPriority(Thread.MIN_PRIORITY); // 1
        tAlta.setPriority(Thread.MAX_PRIORITY); // 10

        tBaja.start(); tAlta.start();
        tBaja.join(); tAlta.join();

        //Ejercicio 4.2 join()
        Thread tareaLarga = new Thread(() -> {
            try{
                System.out.println("Tarea larga iniciada...");
                Thread.sleep(60000); //Simila que tarda
                System.out.println("Tarea larga finalizada... ");
            } catch(InterruptedException e){
                System.out.println("Hilo interrumpido: " + e.getMessage());
            };
        });

        tareaLarga.start();
        Thread.sleep(100); //El main espera.
        tareaLarga.interrupt();   //Se inturrumpe el hilo secundario.
        tareaLarga.join();        //Espera que termine todo.

        System.out.println("Main Finalizado.");

    }    
}

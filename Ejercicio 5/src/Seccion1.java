class Seccion1 {
    static void ejecutar() throws InterruptedException{
        /* Ejercicio 1.1
        *star() le pide a la JVM que ejecute run() en un hilo nuevo 
        * Si llamo run() directamente ejecutaria en el hilo actual
         */

        TareaHilo h1 = new TareaHilo("Hilo-A");
        TareaHilo h2 = new TareaHilo("Hilo-B");
        TareaHilo h3 = new TareaHilo("Hilo-C");
        h1.start();
        h2.start();
        h3.start();

        //join() espera que los hilos termine antes de continuar
        h1.join(); h2.join(); h3.join();

        //Ejecicio 1.2 
        //El Runnable se pasa el constructor de thread
        TareaRunnable tarea = new TareaRunnable("Runnable");
        Thread t1 = new Thread(tarea);
        Thread t2 = new Thread(tarea);

        t1.start();
        t2.start();

        t1.join(); t2.join();
        
    }    
}

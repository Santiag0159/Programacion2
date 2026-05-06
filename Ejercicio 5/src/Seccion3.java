class Seccion3 {
    static void ejecutar() throws InterruptedException{
        //Ejercicio 3.1 synchonized en el metodo
        ContadorSincronizado c1 = new ContadorSincronizado();

        Thread t1 = new Thread(() ->{
            for(int i = 0; i < 10000; i++) c1.incrementar();
        });
        Thread t2 = new Thread(() -> {
            for(int i = 0; i < 10000; i++) c1.incrementar();
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Con metodo Synchorized (Debe ser 20000): " + c1.getValor());

        //Ejercicio 3.2 Bloque Synchonized
        ContadorSincronizado c2 = new ContadorSincronizado();
        Thread t3 = new Thread(() -> {
            for(int i = 0; i < 10000; i++) c2.incrementarConBloque();
        }); 
        Thread t4 = new Thread(() -> {
            for(int i = 0; i < 10000; i++) c2.incrementarConBloque();
        });

        t3.start();
        t4.start();
        t3.join();
        t4.join();

        System.out.println("Con metodo Sincronizado con bloque (Deberia ser 20000): " + c2.getValor());

    }    
}

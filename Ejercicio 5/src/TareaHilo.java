//1.1 Hereda de Thread y sobrescribe el run()
class TareaHilo extends Thread{
    private String nombreHilo;

    public TareaHilo(String nombrehilo){
        this.nombreHilo = nombrehilo;
    }

    @Override
    public void run(){
        for(int i=1; i <= 5; i++){
            System.out.println(nombreHilo + " -> " + i);
        }
    }
}

//1.2 Implementa Runnable y provee la tarea en run()
class TareaRunnable implements Runnable{
    private String nombre;

    public TareaRunnable(String nombre){
        this.nombre = nombre;
    }

    @Override
    public void run(){
        for(int i = 1; i<=5; i++){
            System.out.println(nombre + " -> " + i);
        }
    }
}

//2.1 Sin sincronizacion: Expuesto a condiciones de carrera
class Contador{
    private int valor = 0;

    public void incrementar(){
        valor++;
    }

    public int getValor(){return valor;}

}

//3.1 con synchronized en el metodo. Solo un hilo a la vez
class ContadorSincronizado{
    private int valor = 0;

    public synchronized void incrementar(){
        valor++;
    }

    //3.2 Bloque sincronizado
    public void incrementarConBloque(){
        synchronized(this){
            valor++;
        }
    } 
    public int getValor(){return valor;}

}
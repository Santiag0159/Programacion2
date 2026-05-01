 class Seccion3 {
    static void ejecutar(){
        /* Ejercicio 3.1 y 3.2 
        * Polimorfismo con herencia
        * Java decide en tiempo de ejecucion que procesar() llamar
        */ 
       Documento doc1 = new Factura();
       Documento doc2 = new Recibo();

       doc1.procesar();
       doc2.procesar();

       //Ejecicio 3.3 sobrecarga de clase hija
       //Necesitamos el tipo de factura para aceder a la sobrecarga
       Factura factura = new Factura();
       factura.procesar(true);

    }    
}

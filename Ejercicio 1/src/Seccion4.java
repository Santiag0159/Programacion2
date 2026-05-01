class Seccion4{
    //4.2 
    static void enviarAImprimir(Exportable documentoExportable){
        System.out.println("Enviando a imprimir: ");
        documentoExportable.exportar();
    }

    static void ejecutar(){

        //Ejercicio 4.1
        Factura factura = new Factura();
        factura.exportar();
        factura.registrarAuditoria();


        //Ejercicio 4.2
        enviarAImprimir(factura);

    }
}
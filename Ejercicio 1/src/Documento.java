abstract class Documento {
    //Metodo abstracto sin cuerpo
    public abstract void procesar();
}

class Factura extends Documento implements Exportable, Auditable{

    //Sobreescritura del metodo abstracto
    @Override
    public void procesar() {
        System.out.println("Procesando factura...");
    }

    //Sobre carga agrega una variable
    public void procesar(boolean esUrgente){
        System.out.println("Factura urgente: " + esUrgente);
    }

    //Implemetacion obligatoria de Exportable
    @Override
    public void exportar(){
        System.out.println("Factura exportada ");
    }

    @Override
    public void registrarAuditoria(){
        System.out.println("Auditoria registada para esta factura.");
    }
}

class Recibo extends Documento{

    @Override
    public void procesar(){
        System.out.println("Recibo: procesando comprobante de pago.");
    }
}

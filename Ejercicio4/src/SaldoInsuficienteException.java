//Checked: hereda de exception -> el compilador obliga a manejarla con try-catch
class SaldoInsuficienteException extends Exception {

    public SaldoInsuficienteException(String mensaje){
        super(mensaje);
    }
}

//Unchecked: hereda de RuntimeException -> el compilador no obliga a manejarla con try-catch
class ProductoInvalidoException extends RuntimeException {
    public ProductoInvalidoException(String mensaje){
        super(mensaje);
    }
}
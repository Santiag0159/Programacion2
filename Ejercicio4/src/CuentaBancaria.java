class CuentaBancaria {
    private double saldo;
    
    public CuentaBancaria(double saldoInicial){
        this.saldo =  saldoInicial;
    }

    //throws: indica que este metodo puede lanzar una checked exception
    public void retirar(double monto) throws SaldoInsuficienteException{
        if(monto > saldo){
            throw new SaldoInsuficienteException(
                "Saldo insuficiente. Disponible: " + saldo + ", Solicitado: " + monto);
        }
        saldo -= monto;
        System.out.println("Retiro exitoso. saldo actual: " + saldo);
    }
}

class Producto{
    private String nombre;
    private double precio;

    //Constrtor
    public Producto(String nombre, double precio){
        if(precio <= 0){
            throw new ProductoInvalidoException("El precio debe ser mayor a cero. Precio proporcionado: " + precio);
        }
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public String toString(){return nombre + " ($" + precio + ")";}

}
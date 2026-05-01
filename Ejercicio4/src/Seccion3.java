class Seccion3 {
    static void ejecutar(){
        //Ejercicio 3.1 Checked -> el compilador obliga al try/catch
        CuentaBancaria cuenta = new CuentaBancaria(500.0);
        try{
            cuenta.retirar(200.0); //Retiro valido
            cuenta.retirar(450.0); //Lanza exception
        } catch(SaldoInsuficienteException e){
            System.out.println("Exception checked: " + e.getMessage());
        }

        //Ejercicio 3.2 Uncheck -> sin try/catch el programa falla
        try{
            Producto p = new Producto("Silla", -50.0);
        } catch (ProductoInvalidoException e){
            System.out.println("Exception unchecked: " + e.getMessage());
        }
    }    
}
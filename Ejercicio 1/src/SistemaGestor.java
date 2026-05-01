/** * Clase que representa un sistema gestor con una constante y un metodo para mostrar su configuracion.*/
class SistemaGestor{
    // Constante que representa el numero maximo de conexiones permitidas en el sistema
    public static final int MAX_CONEXIONES = 10;
 
    // Metodo que imprime el valor
    public void mostrarConfiguracion() {
        int var = 1; //variable local 

        /*
         * Imprime el valor de la variable en la consola.
         * Muesto como puedo comentar en varias lineas
         * Tambien imprime el valor de constante MAX_CONEXIONES
         */
        System.out.println("Valor de la variable: " + var);
        System.out.println("Valor de la constante MAX_CONEXIONES: " + MAX_CONEXIONES);
    }
}

class CuentaBancaria {
    //
    private String numeroCuenta; //Variables privadas: Solo accesibles dentro de la clase
    private double saldo;

    public CuentaBancaria(String numeroCuenta, double saldo){
        this.numeroCuenta = numeroCuenta; 
        this.saldo = saldo;
    }

    public void depositar(double monto){
        if (monto <= 0) {
            System.out.println("Error: el monto tiene que ser positivo.");
            return;
        }
        saldo += monto; //Actualiza el saldo sumando el monto depositado
        System.out.println("Deposito exitoso. Nuevo saldo: " + saldo);
    }
    public double getSaldo(){return saldo;}
    public String getNumeroCuenta(){return numeroCuenta;}

}
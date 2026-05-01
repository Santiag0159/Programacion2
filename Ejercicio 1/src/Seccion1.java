class Seccion1 {
    static void ejecutar(){

        // Ejercicio 1 y 2 sistema gestor
        SistemaGestor gestor = new SistemaGestor();
        gestor.mostrarConfiguracion();

        //Ejercicio 1.3: cuenta bancaria
        CuentaBancaria cuenta = new CuentaBancaria("CBU_123131", 5000000);
        cuenta.depositar(12000.0);
        cuenta.depositar(-120000); //Probar la validacion...
        System.out.println("Saldo final: " + cuenta.getSaldo());

    }
    
}
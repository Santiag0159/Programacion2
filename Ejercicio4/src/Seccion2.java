class Seccion2{
    //2.1 valida entradas y lanza exception
    static void registrarUsuario(String nombre, int edad){
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacio.");
        }
        if (edad < 0 ){
            //2.2 Mensaje explicito y especifico
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        System.out.println("Usuario registrado: " + nombre + " (Edad: " + edad + ")");
    }
    static void ejecutar(){
        //Ejercicio 2.1 y 2.2 captura espesificas de Illegal Argument Exception
        try{
            registrarUsuario("Santiago", 24); //Valido
            registrarUsuario("Noelia",-25); // Lanza la excepcion
        } catch(IllegalArgumentException e){
            System.out.println("Error de validacion: " + e.getMessage());
        }

        try{
            registrarUsuario("", 23); //Nombre vacio
        } catch (IllegalArgumentException e){
            System.out.println("Error de validacion: " + e.getMessage());
        }
    }
}
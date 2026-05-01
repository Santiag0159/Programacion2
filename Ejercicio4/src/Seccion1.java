class Seccion1 {
    static void ejecutar(){
        //Ejercicio 1.1: try/catch
        try{
            int numero = Integer.parseInt("abc");
        } catch(NumberFormatException e){
            System.out.println("Mensaje: " + e.getMessage());
            System.out.println("Tipo: " + e.getClass().getName());
        }
        //Ejercicio 1.2
        try{
            int resultado = 10 / 0;
        } catch (ArithmeticException e){
            System.out.println("Error aritmetico: " + e.getMessage());
        } finally{
            System.out.println("Limpieza final");
        }

        //Ejercicio 1.3
        String entrada = "0";
        try{
            int numero = Integer.parseInt(entrada);
            int resultado = 100 / numero;
            System.out.println("Resultado: " + resultado);
        }catch (NumberFormatException | ArithmeticException e){
            System.out.println("Error de calculo o conversion: " + e.getMessage());
        }
    }    
}

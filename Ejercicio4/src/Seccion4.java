import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

class Seccion4{
    static void ejecutar(){
        
        /*Ejercicio 4.1
         *Buffered Reader implementa AutoCloseable: Java lo ?/cierra automaticamente 
         al salir del bloque try, haya o no exception*/ 
         try(BufferedReader br = new BufferedReader(new FileReader("personas.txt"))){
            String linea;
            while((linea = br.readLine()) != null){
                System.out.println(linea);
            }
         } catch(IOException e){
            System.out.println("Error al leer el archivo: " + e.getMessage());
         }
    }
}
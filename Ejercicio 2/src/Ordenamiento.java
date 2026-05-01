import java.util.Arrays;

public class Ordenamiento {

    static void ejecutar(){

        String[] nombres = {
            "Santiago","Noelia","Noemi","Nicolas","Ricardo"
        };

        //Array.sort() ordena el arreglo
        Arrays.sort(nombres);

        System.out.println("Ordenado: " + Arrays.toString(nombres));

        //Binary Search requiere que el arreglo este ordenado primero
        int posicion = Arrays.binarySearch(nombres, "Santiago");

        System.out.println("Santiago encontrado en indice:  "+ posicion);

    }
    
}

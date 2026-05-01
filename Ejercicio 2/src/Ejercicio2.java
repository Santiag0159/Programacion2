//Importamos las utilidades de java que vamos a usar 
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Ejercicio2{
    static void ejecutar(){

        //2.1 ArrayList
        ArrayList<String> lista = new ArrayList<>();

        lista.add("Santiago");
        lista.add("Valentino");
        lista.add("Morales");

        lista.set(1,"Nicolas"); //Cambia el valor
        String primero = lista.get(0); //Muesta
        lista.remove(lista.size() - 1); //Elimina el ultimo

        System.out.println("ArrayList:  "+ lista);
        System.out.println("Primero elemento:  "+ primero);

        //2.2 - Lista inmutable vs LinkedList
        List<String> inmutable = List.of("Rojo","Verde","Amarrillo");

        try{
            inmutable.add("Amarrillo");
        } catch(UnsupportedOperationException e){
            System.out.println("Error esperado: Lista inmutable");
        }

        //LinkedList 
        LinkedList<String> enlazada = new LinkedList<>();
        enlazada.add(1,"Amarrillo");     //Insercion en el medio
        System.out.println("LinkedList:  "+ enlazada);
    }    
}

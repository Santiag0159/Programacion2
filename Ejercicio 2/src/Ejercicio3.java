import java.util.ArrayDeque;
import java.util.HashSet;

public class Ejercicio3 {
    static void ejecutar(){
        //3.1 - Unicidad en HASHSET
        HashSet<Integer> conjunto = new HashSet<>();
        conjunto.add(10);
        conjunto.add(10); //Duplicado, ignorado
        conjunto.add(10); //Duplicado, ignorado

        System.out.println("Tamaño (debe ser 1):  "+ conjunto.size());
        System.out.println("Contiene 10?: "+ conjunto.contains(10));

        conjunto.remove(10);
        System.out.println("Despues de eliminar:  "+ conjunto);

        //3.2 - ArrayDeque
        ArrayDeque<String> deque = new ArrayDeque<>();
        deque.addLast("Medio");
        deque.addFirst("Inicio");
        deque.addLast("Final");

        System.out.println("Deque:  "+deque);
        System.out.println("Remove first:  " + deque.removeFirst());
        System.out.println("Remove Last: "+ deque.removeLast());
        System.out.println("Deque Final:  "+deque);

    }
    
}

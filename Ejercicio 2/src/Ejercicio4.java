import java.util.HashMap;
import java.util.TreeMap;

public class Ejercicio4 {
    static void ejecutar(){
        //4.1 - HashMap
        HashMap<Integer,String> hashMap = new HashMap<>();
        hashMap.put(1,"Santiago" );
        hashMap.put(2, "Noelia");
        hashMap.put(3,"Noemi");

        System.out.println("get(2):  "+hashMap.get(2));
        hashMap.replace(2, "Nicolas");
        System.out.println("Despues del replace:  "+ hashMap.get(2));
        hashMap.remove(3);
        System.out.println("HashMap: "+ hashMap);

        //4.2 - Treemap
        TreeMap<Integer,String> treeMap = new TreeMap<>();
        treeMap.put(3,"Noemi");
        treeMap.put(1,"Noelia");
        treeMap.put(2, "Santiago");
        
        System.out.println("TreeMap ordenado: ");
        for(Integer clave : treeMap.keySet()){
            System.out.println(clave + "=" + treeMap.get(clave) + " ");
        }
        System.out.println();

    }
}

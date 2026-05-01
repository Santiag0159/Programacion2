import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Seccion3 {
    static void ejecutar(){
        
        //Ejercicio 3.1 map()
        System.out.println("Mayusculas: ");
        Stream.of("Santiago", "Nicolas","Noelia")
        .map(s -> s.toUpperCase())
        .forEach(s -> System.out.println(s + " "));
        System.out.println("\n");

        //Ejercicio 3.2 mapToInt()
        int sumaLetras = Stream.of("Santiago", "Nicolas","Noelia")
        .mapToInt(s -> s.length())
        .sum();
        System.out.println("Suma de letras: " + sumaLetras);

        //Ejercicio 3.3 flatMap() y filter()
        List<List<String>> datos = Arrays.asList(
            Arrays.asList("Santiago","Nicolas","Adrian"),
            Arrays.asList("Noelia","Noemi"),
            Arrays.asList("Ricardo", "Lucas")
        );
        long conMasDe4 = datos.stream()
        .flatMap(l -> l.stream())
        .filter(s -> s.length() > 4)
        .count();
        System.out.println("Nombres con mas de 4 letras: " + conMasDe4);

        //Ejercicio 3.4: sorted() 
        System.out.println("Orden Natural: ");
        Stream.of("Santiago", "Nicolas","Noelia")
        .sorted()
        .forEach(s -> System.out.println(s + " "));
        System.out.println("\n");

        System.out.println("Orden por longitud: ");
        Stream.of("Santiago","Nicolas","Noelia")
        .sorted((a, b) -> a.length() - b.length())
        .forEach(s -> System.out.println(s + " "));
        System.out.println("\n");

    }
}
import java.util.stream.Stream;

public class Seccion2{
    static void ejecutar(){

        //Ejercicio 2.1:
        long total = Stream.of(2,4,6,8,3,6,9)
        .distinct()
        .skip(1)
        .limit(3)
        .count();

        System.out.println("Total Elementos: " + total);

        //Ejercicio2.2

        System.out.println("Elementos mayores a 3: ");
        long conteo = Stream.of(1,4,6,8,3,4,7)
        .filter(s -> s > 3)
        .peek(n -> System.out.println("  peek: " + n))
        .count();
        System.out.println("Conteo: " + conteo);

    }
}

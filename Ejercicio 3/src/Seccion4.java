import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Seccion4{
    static void ejecutar(){

        //Ejercicio 4.1
        boolean alguno = Stream.of(2,5,7,3,6,2,3).anyMatch(n -> n > 5 );
        boolean todos = Stream.of(2,1,3,4,5,7,8,9).allMatch(n -> n > 0 );
        boolean ninguno = Stream.of(2,1,4,6,3,8).noneMatch(n -> n > 10 );

        System.out.println("Anymatch/Algunos > 5: " + alguno);
        System.out.println("Allmatch/Todos > 0: " + todos);
        System.out.println("Nonematch/Ninguno > 10: " + ninguno);

        //Ejercicio 4.2
        Optional<Integer> primerPar = Stream.of(1,3,4,7,8)
        .filter(n -> n % 2 == 0)
        .findFirst();
        if (primerPar.isPresent()) {
            System.out.println("Primer par: "+ primerPar.get());
        }

        //Ejercicio 4.3 
        Optional<Integer> suma = Stream.of(1,2,3,4,5)
        .reduce((a, b) -> a + b);
        System.out.println("Suma total: " + suma.get());

        //Ejercicio 4.4
        List<Integer> sinDuplicados = Stream.of(2,1,2,4,6,6)
        .distinct()
        .collect(Collectors.toList());
        System.out.println("Sin duplicados: " + sinDuplicados);

        //Mapa de personas
        List<Persona> personas = List.of(
            new Persona(1,"Santiago"),
            new Persona(2, "Nicolas"),
            new Persona(3, "Noelia")
        );
        Map<Integer, String> mapaPersonas = personas.stream()
        .collect(Collectors.toMap(p -> p.getDni(), p -> p.getNombre()));
        System.out.println("Mapa de personas: " + mapaPersonas);

    }
}
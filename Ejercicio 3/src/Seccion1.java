import java.util.Arrays;
import java.util.List;
import java.util.function.*;

public class Seccion1{

    static void ejecutar(){
        //Ejercicio 1.1
        Predicate<Integer> esPar = n -> n % 2 == 0;
        System.out.println("4 es par? "+ esPar.test(4));
        System.out.println("7 es par? "+ esPar.test(7));

        Function<String,Integer> longitud = s -> s.length();
        System.out.println("Longitud de 'Santiago': " + longitud.apply("Santiago"));

        Consumer<Integer> imprimir = n -> System.out.println("Consumer: " + n);
        imprimir.accept(42);

        Supplier<Double> aleatorio = () ->Math.random();
        System.out.println("Numero aleatorio: " + aleatorio.get());

        //Ejercicio 1.2
        List<String> texto = Arrays.asList("Santiago","Nicolas","Noelia","Noemi","Gonzalez","Morales");

        texto.sort((a, b) -> a.length() - b.length());
        System.out.println("Ordenados por Longitud: " + texto);

        //Ejercicio 1.3
        ToIntFunction<String> longitudPrimitiva = s -> s.length();
        System.out.println("ToIntFunction 'Java': "+ longitudPrimitiva.applyAsInt("Java"));

        IntPredicate esParPrimitivo = n -> n % 2 == 0;
        System.out.println("IntPredicate 8 es par?: " + esParPrimitivo.test(8));
        

    }

}
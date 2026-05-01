import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

//Clase modelo 

class Empleado implements Comparable<Empleado>{
    String nombre;
    int edad;

    Empleado(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    //5.1 Orden por edad.
    @Override
    public int compareTo(Empleado otro){
        return Integer.compare(this.edad, otro.edad);
    }

    @Override
    public String toString(){
        return nombre + "( "+ edad + " )";
    }

    //5.2 Orden por nombre
    static class ComparadorPorNombre implements Comparator<Empleado>{
        @Override
        public int compare(Empleado a, Empleado b){
            return a.nombre.compareTo(b.nombre);
        }
    }

    class seccionOrdenamiento{
        static void Ejecutar(){
            List<Empleado> empleados = new ArrayList<>();
            empleados.add(new Empleado("Santiago", 24));
            empleados.add(new Empleado("Noelia", 25));
            empleados.add(new Empleado("Noemi", 25));

            //5.1 - Orden por edad.
            Collections.sort(empleados);
            System.out.println("Por edad: "+ empleados);

            //5.2 - Ordenar por nombre.
            Collections.sort(empleados, new ComparadorPorNombre());
            System.out.println("Por nombre: " + empleados);

        }
    }

}

public class Matriz {
    static void ejecutar(){
    //Creacion con new: reserva 5 espacios 
    int [] numeros = new int[5];

    //Asignacion de valores
    numeros[0] = 50;
    numeros[1] = 60;
    numeros[2] = 70;
    numeros[3] = 80;
    numeros[4] = 90;

    //Cambio de valor 
    numeros[2] = 77;

    int ultimo = numeros[numeros.length - 1];

    System.out.println("Tercer elemento actualizado: " + numeros[2]);
    System.out.println("Ultimo elemento: " + ultimo);

    }
}

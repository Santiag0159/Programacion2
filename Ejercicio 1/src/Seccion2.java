class Seccion2{
    static void ejecutar(){
        //Ejercicio 2.1: reporte con y sin retorno
        Reporte reporte = new Reporte();
        reporte.generarEncabezado();
        System.out.println(reporte.generarCuerpo());

        //Ejercicio 2.2: sobrecarga de constructores

        Usuario usuario1 = new Usuario();
        Usuario usuario2 = new Usuario("Santiago");
        Usuario usuario3 = new Usuario("Noelia", 25);
        System.out.println(usuario1 + "  " + usuario2 + "  "+ usuario3 );

        usuario2.actualizarPerfil("ejemplo@gmail.com");
        usuario2.actualizarPerfil("Ejemplo@gmail.com", 123321);

        //Ejercicio 2.3: Varargs
        reporte.agregarSecciones("Introduccion","Desorrollo","Conclusiones","Final");
        reporte.agregarSecciones(); //Sin argumentos: tambien es valido

    }
}
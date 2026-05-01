class Usuario{
    private String nombre;
    private int edad;
    private String correo;
    private int telefono;

    //Constructor por defecto
    public Usuario(){
        this.nombre = "Sin nombre";
    }

    //Constructor con nombre
    public Usuario(String nombre){
        this.nombre = nombre;
    }
    //Constructor con nombre y edad
    public Usuario(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    //SobreCarga de meteodos: mismo nombre, distinta firma
    public void actualizarPerfil(String correo){
        this.correo = correo;
        System.out.println("Cooreo actualizado: " + correo);
    }

    public void actualizarPerfil(String correo, int telefono){
        this.correo = correo;
        this.telefono = telefono;
        System.out.println("Correo: " + correo + ", Telefono: " + telefono);
    }
    @Override
    public String toString(){
        return nombre + ", "+ " Edad: " + edad + ", Correo: " + correo + ", Telefono: " + telefono;
    }
}

class Reporte{

    //Metodo sin rentorno:
    public void generarEncabezado(){
        System.out.println("Encabezado del reporte ");
    }

    //Metodo con retorno:
    public String generarCuerpo(){
        return "Cuerpo del reporte";
    }

    //Varargs: Permite pasar un numero variable de argumentos
    public void agregarSecciones(String... secciones){
        if(secciones.length == 0){
            System.out.println("Sin secciones agregadas");
            return;
        }
        for(String s : secciones){
            System.out.println("Seccion: " + s);
        }
    }
}
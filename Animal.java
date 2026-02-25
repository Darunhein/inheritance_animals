public class Animal {

    //Atributes
    protected String nombre;
    protected int edad;

    //Construct
    public Empleado (String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    //ShowInfo
    public void hacerSonido() {
        System.out.println("El animal: " + this.nombre + "Hace un Sonido");   
        System.out.println("Edad: " + this.edad);
        System.out.println("\n");
    }
}
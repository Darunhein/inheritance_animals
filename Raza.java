public class Bono extends Empleado {

    //Atributes
    protected String raza;

    //Construct Calling the parent
    public Raza (String nombre, int edad, String raza) {
        
        super(nombre, edad);

        this.raza = raza;
    }

    //Override Method
    @Override
    public void hacerSonido() {
        System.out.println("El animal: " + this.nombre + "Hace un Sonido");   
        System.out.println("Edad: " + this.edad);
        System.out.println("La Raza del" + this.nombre + " es: " + this.raza);
        System.out.println("\n");
    }
}
package modelo;

abstract class mascota {

    String nombre;
    int edad;

    public mascota(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public abstract void hacerSonido();
}
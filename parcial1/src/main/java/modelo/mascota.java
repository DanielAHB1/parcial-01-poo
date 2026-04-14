package modelo;

abstract class mascota {

    String nombre;
    String arma;

    public mascota(String nombre, String arma) {
        this.nombre = nombre;
        this.arma = arma;
    }

    public abstract void hacerSonido();
}
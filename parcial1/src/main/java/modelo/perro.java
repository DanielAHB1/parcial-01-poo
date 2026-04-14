package modelo;

public class perro extends mascota implements Mostrable{
    public perro(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido(){
        System.out.println(nombre + ": Woof");
    }

    @Override
    public void mostrarInfo(){
        System.out.println(nombre + ": You can call me " + nombre + ", or Kuutar, or Moon Goddess..." + "\n" + "Whatever you prefer. I'm used to having many names. " +
                "\n" + "The moon's blessing is yours, whenever you might find yourself in need");

    }
}


package modelo;

public class gato extends mascota implements Mostrable {
    public gato (String nombre, int edad){
        super(nombre, edad);
    }

    @Override
    public void mostrarInfo() {
        System.out.println(nombre + ": Pleasure to meet you. I'm " + nombre + " head of the Curatorium of Secrets. " +
                "\n" + "You may have heard a few rumors about me, but don't let that trouble you — fact or fiction, " +
                "\n" + "I assure you it won't impact our collaboration.");
    }

    @Override
    public void hacerSonido() {
        System.out.println("Miau Miau nigga ");
    }
}

package modelo;

public class gato extends mascota implements Mostrable {
    public gato (String nombre, String arma){
        super(nombre, arma);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("\n" + nombre + ": Well met. I am" + nombre + ", Patissiere Supreme and master of precision gastronomy. " +
                "\n" + "As an esteemed guest of the divine, you deserve the finest cuisine Teyvat has to offer." +
                "\n" + " I hope my work is to your satisfaction." +
                "\n" + "If you have an interest in the culinary arts, allow me to introduce you to the wonderful world of haute cuisine." +
                "\n" + " I just hope you're mentally prepared for the undertaking. I don't tolerate a quitter.");
        System.out.println("\nArma: " + arma);
    }


    @Override
    public void hacerSonido() {
        System.out.println("\nGoose on the loose!");
    }
}

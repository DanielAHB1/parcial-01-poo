import modelo.perro;
import modelo.gato;

public class Main {
    public static void main(String[] args) {
        perro perro = new perro("Columbina", "Nocturne's Curtain Call");
        gato gato = new gato("Escoffier", "Symphonist of Scents");

        perro.mostrarInfo();
        perro.hacerSonido();

        System.out.println("------------------------");

        gato.mostrarInfo();
        gato.hacerSonido();
    }

}
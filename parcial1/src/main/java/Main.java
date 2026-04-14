import modelo.perro;
import modelo.gato;

public class Main {
    public static void main(String[] args) {
        perro perro = new perro("Columbina", 3);
        gato gato = new gato("Nefer", 3);

        perro.mostrarInfo();

        System.out.println("------------------------");

        gato.mostrarInfo();
    }

}
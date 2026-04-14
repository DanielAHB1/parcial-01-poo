package modelo;

public class perro extends mascota implements Mostrable{
    public perro(String nombre, String arma) {
        super(nombre, arma);
    }

    @Override
    public void hacerSonido(){
        System.out.println("\n" + nombre + ": Dormi cara columbula\n" +
                "O columbula mea\n" +
                "Splendeat fenestra\n" +
                "Adsint somnia flora.\n" +
                "O cara filia lunae\n" +
                "Neve plumam pulvis foedet tuam\n" +
                "Nec iam complexum alma\n" +
                "Capias bona, somnias a luna." +
                "Dormi cara columbula\n" +
                "O columbula mea\n" +
                "Splendeat fenestra\n" +
                "Adsint somnia flora.\n" +
                "O cara filia lunae\n" +
                "Neve plumam pulvis foedet tuam\n" +
                "Nec iam complexum alma\n" +
                "Capias bona, somnias a luna."
        );
    }

    @Override
    public void mostrarInfo(){
        System.out.println(nombre + ": You can call me " + nombre + ", or Kuutar, or Moon Goddess..." + "\n" + "Whatever you prefer. I'm used to having many names. " +
                "\n" + "The moon's blessing is yours, whenever you might find yourself in need");
        System.out.println("\nArma: " + arma);
    }


}


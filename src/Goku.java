public class Goku extends Personaje{
    public Goku() {
        super();
    }

    public void kamehameha() {
        System.out.println(String.format("%s lanza kamehameha \n", getNombre()));
    }
}

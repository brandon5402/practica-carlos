
public class Main {
    public static void main(String[] args) {
        Goku goku = new Goku();
        Vegeta vegeta = new Vegeta();
        Piccolo piccolo = new Piccolo();

        goku.setNombre("Goku");
        goku.setRaza("Saiyan");
        goku.setNivelDePoder(9000);
        goku.setVida(1000);

        vegeta.setNombre("Vegeta");
        vegeta.setRaza("Saiyan");
        vegeta.setNivelDePoder(16000);
        vegeta.setVida(3000);

        piccolo.setNombre("Piccolo");
        piccolo.setRaza("Namekiano");
        piccolo.setNivelDePoder(3000);
        piccolo.setVida(400);

        goku.mostrarInfo();
        goku.atacar();
        goku.kamehameha();

        vegeta.mostrarInfo();
        vegeta.atacar();
        vegeta.finalFlash();

        piccolo.mostrarInfo();
        piccolo.atacar();
        piccolo.makanposapoo();



    }
}
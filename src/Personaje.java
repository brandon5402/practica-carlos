import org.jetbrains.annotations.Nullable;

public class Personaje {
    private String nombre;
    private String raza;
    private int nivelDePoder;
    private int vida;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getNivelDePoder() {
        return nivelDePoder;
    }

    public void setNivelDePoder(int nivelDePoder) {
        if (nivelDePoder <= 0) {
            System.out.println("Nivel de Poder invalido");
            return;
        }
        this.nivelDePoder = nivelDePoder;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        if (vida <= 0) {
            System.out.println("Vida invalida");
            return;
        }
        this.vida = vida;
    }

    public Personaje() {

    }

    public void mostrarInfo(){
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Raza: " + this.raza);
        System.out.println("Nivel de Poder: " + this.nivelDePoder);
        System.out.println("Vida: " + this.vida);
    }

    public void atacar(){
        System.out.println(this.nombre + " lanza ataque");
    }
}

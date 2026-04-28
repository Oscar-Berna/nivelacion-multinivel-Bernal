import java.util.Scanner;

public class PersonajeBase {

    String nombre     = "Aragorn";
    int    nivel      = 1;
    double vida       = 100.0;
    double vidaMaxima = 100.0;
    boolean estaVivo  = true;
    String clase      = "Guerrero";
    int puntosAtaque  = 15;
    int puntosDefensa = 10;

    String nombreMago = "Gandalf";
    int    nivelMago  = 5;
    double vidaMago   = 80.0;
    String claseMago  = "Mago";
    int    mana       = 120;

    public static void main(String[] args) {

        PersonajeBase p = new PersonajeBase();

        System.out.println("===== PERSONAJE 1 =====");
        System.out.println("Nombre: "    + p.nombre);
        System.out.println("Nivel: "     + p.nivel);
        System.out.println("Vida: "      + p.vida);
        System.out.println("Clase: "     + p.clase);
        System.out.println("Esta vivo: " + p.estaVivo);

        System.out.println("\n===== PERSONAJE 2 (Ejercicio 1A) =====");
        System.out.println(p.nombreMago + " [" + p.claseMago + "] Nv." + p.nivelMago
                + " | Vida: " + p.vidaMago + " | Mana: " + p.mana);

        System.out.println("\n===== CASTING =====");
        int    ataque = 15;
        double dano   = (double) ataque * 1.5;
        String msg    = "Dano: " + dano;
        System.out.println(msg);

        System.out.println("\n===== INGRESO DE DATOS =====");
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa tu nombre de heroe: ");
        String nom = sc.nextLine();
        System.out.print("Ingresa tu nivel: ");
        int niv = sc.nextInt();
        System.out.println("Bienvenido: " + nom + " Nv." + niv);

        System.out.printf("Vida actual: %.1f%%%n", p.vida);
    }
}

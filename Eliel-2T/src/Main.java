import POO.Ordenador;
import POO.Movil;

public class Main {

    public static void main(String[] args) {
        Ordenador pc1 = new Ordenador(
                "Linux", 16, "SA1");
        Ordenador pc2 = new Ordenador(
                "Windows", 32, "SA2"
        );

        Movil movil1 = new Movil("Note 15", "Xiaomi");
        Movil m2 = movil1;

        movil1.estado();
        System.out.println("============================");
        movil1.usar(20);
        System.out.println("============================");
        movil1.cargar(50);
        movil1.estado();
        System.out.println("============================");
        movil1.usar(10);
        movil1.cargar(80);
        movil1.usar(120);
        System.out.println("============================");
        m2.cargar(50);
        System.out.println("============================");
        m2.estado();
        m2 = null;
        System.out.println("============================");
        movil1.estado();

        System.out.println("============================");
        nuevu(movil1);
        movil1.estado();
    }

    public static void nuevu(Movil movil) {
        movil.estado();
        movil = new Movil("16", "Iphone");
        movil.estado();
        movil.setEncendido();
    }
}
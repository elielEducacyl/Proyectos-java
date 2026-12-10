//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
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

        movil1.usar(20);
        System.out.println("============================");
        movil1.cargar(50);
        movil1.estado();
        System.out.println("============================");
        movil1.usar(10);
        movil1.cargar(80);
        movil1.usar(120);

        movil1.estado();
    }
}
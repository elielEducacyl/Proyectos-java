import AcOrdenadores.Aula;
import AcOrdenadores.Ordenador;
import POO.*;

public class Main {

    public static void main(String[] args) {

        Ordenador pc1 = new Ordenador(
                "23", "AMD R7", 16, "Graficos integrados",
                true, "500G sdd", "1TB hdd");

        pc1.mostrar();

        Ordenador[][] ordAula = new Ordenador[5][5];

        for (int i = 0; i < ordAula.length; i++) {
            for (int j = 0; j < ordAula[i].length; j++) {
                ordAula[i][j] = new Ordenador(pc1);
            }
        }
        Aula aula1 = new Aula(
                ordAula, "12A", "12A", "DAW1", "DAW2");
        aula1.mostrarAula();

        Ordenador pc2 = new Ordenador(
                "15", "Ryzen 9", 32, "3080TI",
                true, "1TB n.2", "3TB SDD");

        aula1.mostrarOrdenadores();
        aula1.setAula(pc2, 0, 0);
        aula1.mostrarAula();
        aula1.mostrarOrdenadores();



    }

    public static void nuevu(Movil movil) {
        movil.estado();
        movil = new Movil("16", "Iphone");
        movil.estado();
        movil.setEncendido();
    }
}
import AcOrdenadores.Aula;
import AcOrdenadores.Ordenador;
import POO.*;
import Herencia.*;

public class Main {

    public static void main(String[] args) {

//        Ordenador pc1 = new Ordenador(
//                "23", "AMD R7", 16, "Graficos integrados",
//                true, "500G sdd", "1TB hdd");
//
//        pc1.mostrar();
//
//        Ordenador[][] ordAula = new Ordenador[5][5];
//
//        for (int i = 0; i < ordAula.length; i++) {
//            for (int j = 0; j < ordAula[i].length; j++) {
//                ordAula[i][j] = new Ordenador(pc1);
//            }
//        }
//        Aula aula1 = new Aula(
//                ordAula, "12A", "12A", "DAW1", "DAW2");
//        aula1.mostrarAula();
//
//        Ordenador pc2 = new Ordenador(
//                "15", "Ryzen 9", 32, "3080TI",
//                true, "1TB n.2", "3TB SDD");
//
//        aula1.mostrarOrdenadores();
//        aula1.setOrdenador(pc2, 0, 0);
//        aula1.setOrdenador(pc2, 3, 2);
//        aula1.setOrdenador(pc2, 4, 4);
//        aula1.mostrarAula();
//
//        aula1.mostrarOrdenadores(3, 5);

        Vehiculo vehiculo1 = new Vehiculo("Toyota corolla", "2343-BCD", TipoCombustible.DIESEL);
        Coche coche1 = new Coche("Honca civic", "3454-RAW", TipoCombustible.DIESEL, 3);
        Coche coche2 = new Coche("Honca civic", "3454-RAW", TipoCombustible.DIESEL, 3);

        System.out.println(coche1.toString());
        System.out.println(coche2.equals(coche1));

        for (TipoCombustible tipoCombustible : TipoCombustible.values()) {
            System.out.println(tipoCombustible.toString());
        }

        System.out.println(vehiculo1.getClass().getSimpleName());

    }

    public static void nuevu(Movil movil) {
        movil.estado();
        movil = new Movil("16", "Iphone");
        movil.estado();
        movil.setEncendido();
    }
}
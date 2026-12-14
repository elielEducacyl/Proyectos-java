package POO;

public class Tienda {
    public static void simularRebaja(
            Producto p, double rebaja) {

        double precioFinal = (p.getPrecio() * (1 - rebaja / 100));

        System.out.println("El nuevo precio del producto es: " + precioFinal);
    }
}

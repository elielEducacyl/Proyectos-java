import java.util.Random;

public class JuegoMazmorra {
    // TODO comentarios

    public static final int FILAS = 5;
    public static final int COLUMNAS = 5;
    public static final char JUGADOR = 'J';

    public static void main(String[] args) {
        char[][] tablero = new char[FILAS][COLUMNAS];

        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                tablero[i][j] = '-';
            }
        }
        tablero[0][0] = JUGADOR;

        int[] arr = {1,2,3,4};

        for (int i : arr) {
            preparar(tablero,i);
        }
        imprimir(tablero);
    }

    /**
     * Mensaje de bienvenida
     */
    public static void preparar () {
        System.out.println("=======Bienvenido a la Mazmorra======");
        System.out.println("Empezando la primera ronda");
        System.out.println("=============================");
    }

    /**
     * Metodo que devuelve el nombre y rango del heroe en mayusculas
     *
     * @param nombre nombre del heroe
     * @param rango rango del heroe
     */
    public static void preparar (String nombre, char rango) {
        System.out.println("=======Datos del heroe=======");
        System.out.println("|  Nombre: " + nombre.toUpperCase());
        System.out.println("|  Rango: " + Character.toUpperCase(rango));
        System.out.println("=============================");
    }

    /**
     * Crea un array de mounstros y devuelve su vida
     * con la formula (i+1) * 20
     * @param numMounstros cantidad de mounstros en el juego
     * @return la vida de cada mounstro
     */
    public static int[] preparar (int numMounstros) {
        int[] mounstros = new int[numMounstros];

        for (int i = 0; i < numMounstros; i++) {
            mounstros[i] = (i + 1) + 20;
        }

        return mounstros;
    }

    /**
     * Genera coordenadas aleatorias para los mounstros y
     * los coloca en el tablero
     * @param tablero Tablero donde colocar los munstros
     * @param idMounstro El identificador del munstro que
     *                   se va a colocar
     */
    public static void preparar(char[][]tablero, int idMounstro) {
        Random rand = new Random();

        int filas = rand.nextInt(FILAS);
        int columnas = rand.nextInt(COLUMNAS);

        while (tablero[filas][columnas] != '-') {
            filas = rand.nextInt(FILAS);
            columnas = rand.nextInt(COLUMNAS);
        }
        tablero[filas][columnas] = (char) ('0' + idMounstro);

    }
    //TODO: Bloque de movimiento

    //TODO: bloque de combate

    //TODO: extras

    public static final void imprimir (char[][] tablero) {
        System.out.println("+-----------------+");
        for (int i = 0; i < FILAS; i++) {
            System.out.print("| ");
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.printf(" %c ", tablero[i][j]);
            }
            System.out.println(" |");
        }
        System.out.println("+-----------------+");
    }
}

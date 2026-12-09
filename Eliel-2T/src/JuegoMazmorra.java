import java.util.Random;

public class JuegoMazmorra {
    static final int FILAS = 5;
    static final int COLUMNAS = 5;
    static final char JUGADOR = 'j';

    static int puntuacion = 1;
    static int ronda = 1;
    static char[][] tablero  = new char[FILAS][COLUMNAS];

    static void main() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                tablero[i][j] =  '-';
            }
        }
        tablero[0][0] = JUGADOR;

    }

    public static void preparar() {
        System.out.println("Bienvenido a la mazmorra");
        System.out.println("Ronda 1");
    }

    public static void preparar(String nombre, char rango) {
        System.out.println("[RANGO"+ rango.toString() +"]"+ nombre.toUpperCase());
    }

    public static int[] preaparar(int numMounstros) {
        int[] mounstros = new int[numMounstros];

        for (int i = 0; i < numMounstros; i++) {
            mounstros[i] = (i+1) * 20;
        }

        return mounstros;
    }

    public static void preparar(char[][] tablero, int idMounstro) {
        Random rand = new Random();

        int filas = rand.nextInt(FILAS);
        int columnas = rand.nextInt(COLUMNAS);

        if (tablero[filas][columnas] != '-') {
            filas = rand.nextInt(FILAS);
            columnas = rand.nextInt(COLUMNAS);
        }

        tablero[filas][columnas] = (char) ('0' + idMounstro);
    }

    public static void movimiento () {
        Random rand = new Random();

        int filas = rand.nextInt(FILAS);
        int columnas = rand.nextInt(COLUMNAS);
        boolean hayMounstro = false;
        boolean seMovio = false;
        int movimiento = rand.nextInt(4);
        try {
            mover(movimiento, filas, columnas);
        } catch (ArrayIndexOutOfBoundsException e) {}
    }

    public static void mover(int pos, int filas, int columnas) throws ArrayIndexOutOfBoundsException {
        boolean hayMounstro = false;
        boolean seMovio = false;
        if (tablero[filas][columnas] != '-'
                && tablero[filas][columnas] != JUGADOR) {
            hayMounstro = true;
            // Intentamos realizar uno de los movimientos
            switch (pos) {
                case 0:
                    if (tablero[filas+1][columnas] == '-') {
                        tablero[filas+1][columnas] = tablero[filas][columnas];
                    };
                    seMovio = true;
                case 1:
                    if (tablero[filas][columnas+1] == '-') {
                        tablero[filas][columnas+1] = tablero[filas][columnas];
                    };
                    seMovio = true;
                case 2:
                    if (tablero[filas-1][columnas] == '-') {
                        tablero[filas-1][columnas] = tablero[filas][columnas];
                    };
                    seMovio = true;
                case 3:
                    if (tablero[filas][columnas-1] == '-') {
                        tablero[filas][columnas-1] = tablero[filas][columnas];
                    };
                    seMovio = true;
            }
    }}

}

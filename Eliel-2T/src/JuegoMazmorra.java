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
        System.out.println("[RANGO"+ Character.toUpperCase(rango) +"]"+ nombre.toUpperCase());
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

    // TODO: metodo de movimiento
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

    public static void movimiento (char direccion) {
        direccion = Character.toUpperCase(direccion);
        int fila = 0, columna = 0;
        // Encontramos la posicion actual del jugador
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (tablero[i][j] == JUGADOR) {
                    fila = i;
                    columna = j;
                }
            }
        }

        // Mover al personaje dependiendo de la letra optenida
        switch (direccion) {
            case 'W':
                if (!(tablero.length-1 > 0))
                    return;
                if (tablero[fila-1][columna] == '-') {
                    tablero[fila-1][columna] = JUGADOR;
                    tablero[fila][columna] = '-';
                } else {
                    return;
                }
            case 'A':
                if (tablero[fila].length-1 < 0 )
                    return;
                if (tablero[fila][columna-1] == '-') {
                    tablero[fila+1][columna] = JUGADOR;
                    tablero[fila][columna] = '-';
                } else
                    return;
            case 'S':
                if (tablero.length+1 > FILAS )
                    return;
                if (tablero[fila+1][columna] == '-') {
                    tablero[fila+1][columna] = JUGADOR;
                    tablero[fila][columna] = '-';
                } else
                    return;
            case 'D':
                if (tablero[fila].length+1 > COLUMNAS )
                    return;
                if (tablero[fila][columna+1] == '-') {
                    tablero[fila][columna+1] = JUGADOR;
                    tablero[fila][columna] = '-';
                } else
                    return;
            default: return;
        }
    }

    public static void combatir () {
        ronda++;
        System.out.println("======== Pasando A Ronda: " + ronda + " ========");
    }

    public static boolean combatir (int vidaHeroe) {
        if (vidaHeroe > 0) {
            return true;
        } else {
            System.out.println("El heroe a muerto ");
            return false;
        }
    }

    public static int combatir (int vidaHeroe, int daño) {
        vidaHeroe -= daño;

        if (vidaHeroe <= 0) {
            return 0;
        } else
            return vidaHeroe;
    }

    public static int combatir (char[][] tablero) {
        int fila = 0, columna = 0;
        // Encontramos la posicion actual del jugador
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (tablero[i][j] == JUGADOR) {
                    fila = i;
                    columna = j;
                }
            }
        }

        if (tablero.length - 1 > 0 ||
                tablero[fila-1][columna] != '-') {
            return tablero[fila-1][columna];
        } else if (tablero.length + 1 > FILAS-1 ||
                tablero[fila+1][columna] != '-') {
            return tablero[fila+1][columna];
        } else if (tablero[fila].length - 1 > 0 ||
                tablero[fila][columna-1] != '-') {
            return tablero[fila][columna-1];
        } else if (tablero[fila].length + 1 > COLUMNAS-1 ||
                tablero[fila][columna+1] != '-') {
            return tablero[fila][columna-1];
        } else
            return 1;
    }
}
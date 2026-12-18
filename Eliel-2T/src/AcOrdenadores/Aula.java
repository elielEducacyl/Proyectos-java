package AcOrdenadores;

public class Aula {
    // TODO cada ordenador debe ser individualmente modificable
    // Tengo que encontrar la forma de poder modificar
    // individualmente cada elemento de la matriz ordenadores

    // NOTE: Atributos de clase
    private Ordenador[][] ordenadores;
    private String nombre;
    private String ID;
    private String[] cursos;

    // Constructor
    public Aula(Ordenador[][] ordenadores, String nombre,
                String ID, String... cursos) {
        if (ordenadores == null)
            throw new IllegalArgumentException(
                    "Ordenadores no puede ser nulo");
        this.ordenadores = ordenadores;
        this.nombre = nombre;
        this.ID = ID;
        this.cursos = cursos;
    }

    // Segundo constructor en el cual le pasamos el tamaño de la matriz
    public Aula(Ordenador ordenadores, int fila, int columna,
                String nombre, String ID, String... cursos) {
        // comprovamos que exista en primer lugar
        if (fila < 0 || columna < 0)
            throw new IllegalArgumentException(
                    "Fila o columna no puede ser negativa");
        if (ordenadores == null)
            throw new IllegalArgumentException(
                    "Ordenadores no puede ser nulo");

        // Creamos la matriz
        this.ordenadores = new Ordenador[fila][columna];
        // La llenamos con copias
        for (int i = 0; i < this.ordenadores.length; i++) {
            for (int j = 0; j < this.ordenadores[i].length; j++) {
                this.ordenadores[i][j] = new Ordenador(ordenadores);
            }
        }
        this.nombre = nombre;
        this.ID = ID;
        this.cursos = cursos;
    }

    public Ordenador[][] getOrdenadores() {
        return ordenadores;
    }

    public Ordenador getOrdenador(int fila, int columna) {
        if (fila-1 > ordenadores.length ||
                columna-1 > ordenadores.length)
            throw new IllegalArgumentException(
                    "Se exedio el tamaño del array");
        else if (ordenadores[fila-1][columna-1] == null)
            return this.ordenadores[fila-1][columna-1];
        else
            return null;
    }

    public void setOrdenadores(Ordenador[][] ordenadores) {
        if (ordenadores == null)
            throw new IllegalArgumentException(
                    "Ordenadores no puede ser nulo");
        else
            this.ordenadores = ordenadores;
    }

    public void setOrdenador(Ordenador ordenador, int fila, int columna) {
        if (fila > ordenadores.length ||
                columna > ordenadores.length)
            throw new IllegalArgumentException(
                    "Se exedio el tamaño del array");
        else if (ordenador == null)
            System.out.println("No se esta pasando ningun ordenador");

        this.ordenadores[fila][columna] = ordenador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String[] getCursos() {
        return cursos;
    }

    public void setCursos(String[] cursos) {
        this.cursos = cursos;
    }

    // Metodos de clase

    /**
     * Muestra la matriz de forma estetica
     */
    public void mostrarAula() {
        for (int i = 0; i < this.ordenadores.length; i++) {
            System.out.print("{");

            for (int j = 0; j < this.ordenadores[i].length; j++) {
                if (this.ordenadores[i][j] != null)
                    System.out.printf(" [%3s] ", this.ordenadores[i][j].getID());
                else
                    System.out.print(" nul ");
            }

            System.out.println("}");
        }
    }

    /**
     * Muestra cada uno de los ordenadores
     */
    public void mostrarOrdenadores() {
        for (int i = 0; i < this.ordenadores.length; i++) {
            for (Ordenador ord : this.ordenadores[0]) {
                ord.mostrar();
                System.out.println("=======");
            }
        }
    }

    public void mostrarOrdenadores(int fila, int columna) {
        if (fila - 1 > ordenadores.length ||
                columna - 1 > ordenadores.length)
            throw new IllegalArgumentException(
                    "Se exedio el tamaño del array");
        else if (ordenadores[fila - 1][columna - 1] != null)
            ordenadores[fila - 1][columna - 1].mostrar();
        else
            System.out.print(" nul ");
    }

}

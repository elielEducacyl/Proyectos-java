package AcOrdenadores;

public class Aula {
    // TODO cada ordenador debe ser individualmente modificable

    private Ordenador[][] aula;
    private String nombre;
    private String ID;
    private String[] cursos;

    public Aula(Ordenador[][] aula, String nombre, String ID, String... cursos) {
        this.aula = aula;
        this.nombre = nombre;
        this.ID = ID;
        this.cursos = cursos;
    }

    public Ordenador[][] getAula() {
        return aula;
    }

    public void setAula(Ordenador[][] aula) {
        this.aula = aula;
    }

    public void setAula(Ordenador aula, int f, int c) {
        this.aula[f][c] = aula;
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


    public void mostrarAula () {
        for (int i = 0; i < this.aula.length; i++) {
            System.out.print("[");
            for (int j = 0; j < this.aula[i].length; j++) {
                if (this.aula[i][j] != null)
                    System.out.printf(" %3s ", this.aula[i][j].getID());
                else
                    System.out.print(" nul ");
            }
            System.out.println("]");
        }
    }

    public void mostrarOrdenadores () {
        for (int i = 0; i < this.aula.length; i++) {
            for (Ordenador ord : this.aula[0]) {
                ord.mostrar();
                System.out.println("=======");
            }
        }

    }

}

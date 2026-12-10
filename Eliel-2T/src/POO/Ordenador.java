package POO;

public class Ordenador {

    // Atributos de clase
    private String sistemaOperativo;
    private int memoriaRam;
    private String numSerie;
    public boolean encendido;

    // Constructor
    public Ordenador (String sistemaOperativo,
                           int memoriaRam,
                           String numSerie) {
        this.encendido = false;
        this.sistemaOperativo = sistemaOperativo;
        this.memoriaRam = memoriaRam;
        this.numSerie = numSerie;
    }

    // Metodos de la clase
    public void encender() {
        this.encendido = true;
    }
    public void apagar() {
        this.encendido = false;
    }

    public void setMemoria (int memoria){
        this.memoriaRam = memoria;
    }

    public void mostrarDatos () {
        System.out.println("SO: "+this.sistemaOperativo);
        System.out.println("RAM: "+this.memoriaRam);
        if (this.encendido) {
            System.out.println("Esta encendido");
        } else  {
            System.out.println("No esta encendido");
        }
    }
}

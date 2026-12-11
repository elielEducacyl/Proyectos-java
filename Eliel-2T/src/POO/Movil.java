package POO;

/* metodos getter y setter
   comprobar en el set encendio
   comprobar que la bateria sea meyor que -1
   hacer 1 metodos publicos: usar (min) y cargar (new bat)
   usar solo se puede usar si el movil esta encendido y hay bateria
   cargar va a sumar lo que le pasemos con lo que tenemos (max 99)
   crear un metodo que sea mostrar estado
*/

public class Movil {

    // str modelo, str marca, int bat, bool encendido
    private String modelo;
    private String marca;
    private int bateria;
    private boolean encendido;

    private int uso = 0;

    /**
     * Builder, makes a new phone
     * @param modelo El modelo del telefono
     * @param marca La marca del telefono
     */
    public Movil  (String modelo,
                   String marca) {

        this.modelo = modelo;
        this.marca = marca;
        this.bateria = 0;
        this.encendido = false;
    }

    // Setters y getters
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public void setModelo (String modelo) {
        this.modelo = modelo;
    }
    public void setEncendido() {
        if (this.bateria > 0 )
            encendido = true;
        else
            encendido = false;
        System.out.println("No hay bateria");
    }

    public String getModelo () {
        return this.modelo;
    }
    public String getMarca () {
        return this.marca;
    }

    // Metodos de clase

    /**
     * Carga el dispositivo, le añade bateria
     * y evita que pase de 100
     * @param bateria la bateria que se le va a añadir
     *                en esta carga
     */
    public void cargar (int bateria) {
        if (bateria >= 0)
            encendido = true;
        if (bateria + this.bateria < 100) {
            this.bateria += bateria;
        } else {
            this.bateria = 100;
        }
    }

    /**
     * Uso del telefono, el tiempo de uso y descarga de este
     * @param minutos el tiempo utilizado
     */
    public void usar (int minutos) {
        if (encendido && bateria > 0) {
            uso+= minutos;
            bateria -= minutos;
        } else {
            System.out.println("El movil esta apagado");
            return;
        }

        if (bateria - minutos < 0) {
            this.bateria = 0;
            encendido = false;
        }
    }

    /**
     * Muestra todos los estados del movil
     */
    public void estado () {
        System.out.println("Marca: "+this.marca);
        System.out.println("Modelo: "+this.modelo);
        System.out.println("Bateria: "+this.bateria+"%");
        System.out.println("Usado: "+this.uso+" minutos");
        if (encendido && bateria > 0)
            System.out.println("Esta encendido");
        else
            System.out.println("No esta encendido");
    }
}

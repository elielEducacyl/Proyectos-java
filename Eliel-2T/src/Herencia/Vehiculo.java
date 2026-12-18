package Herencia;

public class Vehiculo {

    private String marca;
    protected String matricula;

    public Vehiculo(String marca, String matricula) {
        this.marca = marca;
        this.matricula = matricula;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void arrancar() {
        System.out.println("El vehiculo "+this.marca+" a arrancado");
    }

}

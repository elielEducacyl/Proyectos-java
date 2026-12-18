package Herencia;

public class Vehiculo {

    private String marca;
    protected String matricula;
    private TipoCombustible combustible;

    public Vehiculo(String marca, String matricula,
                    TipoCombustible combustible) {
        this.marca = marca;
        this.matricula = matricula;
        this.combustible = combustible;
    }

    public TipoCombustible getCombustible() {
        return combustible;
    }

    public void setCombustible(TipoCombustible combustible) {
        this.combustible = combustible;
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

    @Override
    public String toString() {
        return super.toString();
    }
}

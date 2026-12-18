package Herencia;

public class Coche extends Vehiculo {

    public int numPuertas;

    public Coche(String marca, String matricula, TipoCombustible combustible, int numPuertas) {
        super(marca, matricula, combustible);
        this.numPuertas = numPuertas;
    }

    public int getNumPuertas() {
        return numPuertas;
    }

    public void setNumPuertas(int numPuertas) {
        this.numPuertas = numPuertas;
    }

    @Override
    public void arrancar() {
        System.out.println("El coche " + this.getMarca() +
                " con la matricula "+this.getMatricula()+" A arrancado");
    }

    @Override
    public String toString() {
        return "El coche " + this.getMarca() + " con la matricula "
                + this.getMatricula() + " y las puertas " + this.numPuertas
                + " Con el tipo de combustible " + getCombustible();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (!(obj instanceof Coche c)) return false;

        return equals(c);
    }

    private boolean equals(Coche c) {
        return this.matricula == c.matricula &&
                this.getMarca() == c.getMarca();
    }
}

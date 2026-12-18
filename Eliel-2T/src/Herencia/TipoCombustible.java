package Herencia;

public enum TipoCombustible {
    GASOLINA("C"),
    DIESEL("B"),
    ELECTRICO("ECO");

    public final String etiqueta;

    TipoCombustible(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return "etiqueta='" + etiqueta + '\'';
    }
}

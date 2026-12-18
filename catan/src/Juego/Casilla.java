package Juego;

import java.util.Random;

public class Casilla {

    private final int ubicacion;
    private final Recursos recurso;
    private int valor;
    private char propietario;

    // Constructor
    public Casilla(int ubicacion) {
        if (ubicacion < 0 || ubicacion > 11)
            throw new IllegalArgumentException(
                    "No puede haber una casilla en esa posicion");
        this.ubicacion = ubicacion;
        this.recurso = crearRecurso();
        this.valor = crearValor();
    }

    // Getters y setters
    public char getPropietario() {
        return propietario;
    }

    public void setPropietario(char propietario) {
        this.propietario = propietario;
    }

    public Recursos getRecurso() {
        return recurso;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    // Metodos de clase
    private int crearValor() {
        Random rand = new Random();
        return rand.nextInt(6) + 1;
    }

    private Recursos crearRecurso() {
        Random rand = new Random();
        return Recursos.values()[rand.nextInt(Recursos.values().length)];
    }

}
